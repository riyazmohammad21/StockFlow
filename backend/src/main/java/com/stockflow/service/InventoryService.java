package com.stockflow.service;

import com.stockflow.dto.StockAdjustmentRequest;
import com.stockflow.model.Inventory;
import com.stockflow.repository.InventoryRepository;
import com.stockflow.repository.StockMovementRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final StockMovementRepository stockMovementRepository;

    public InventoryService(
            InventoryRepository inventoryRepository,
            StockMovementRepository stockMovementRepository) {

        this.inventoryRepository = inventoryRepository;
        this.stockMovementRepository = stockMovementRepository;
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public List<Inventory> getInventoryByLocation(Long locationId) {
        return inventoryRepository.findByLocationId(locationId);
    }

    public List<Inventory> getLowStockInventory() {
        return inventoryRepository.findLowStock();
    }

    @Transactional
    public Inventory adjustStock(StockAdjustmentRequest request) {

        Long productId = request.productId();
        Long locationId = request.locationId();
        int quantityDelta = request.quantityDelta();

        if (quantityDelta == 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity adjustment must not be zero");
        }

        if (quantityDelta > 0) {
            inventoryRepository.initializeStock(
                    productId, locationId);
        }

        boolean updated = inventoryRepository.adjustStock(
                productId,
                locationId,
                quantityDelta);

        if (!updated) {

            if (inventoryRepository.findByProductAndLocation(
                    productId, locationId).isEmpty()) {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Inventory record not found");
            }

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Adjustment exceeds permissible stock limits");
        }

        stockMovementRepository.recordAdjustment(
                productId,
                locationId,
                quantityDelta,
                request.note(),
                "local-dev");

        return inventoryRepository.findByProductAndLocation(
                productId, locationId)
                .orElseThrow(() -> new IllegalStateException(
                        "Updated inventory record not found"));
    }
}
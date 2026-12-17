package com.stockflow.service;

import com.stockflow.model.Inventory;
import com.stockflow.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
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
}
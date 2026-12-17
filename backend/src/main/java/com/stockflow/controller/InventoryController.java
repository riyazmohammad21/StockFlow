package com.stockflow.controller;

import com.stockflow.dto.StockAdjustmentRequest;
import com.stockflow.model.Inventory;
import com.stockflow.service.InventoryService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public List<Inventory> getAllInventory(
            @RequestParam(name = "locationId", required = false)
            Long locationId) {

        if (locationId != null) {
            return inventoryService.getInventoryByLocation(locationId);
        }

        return inventoryService.getAllInventory();
    }

    @GetMapping("/low-stock")
    public List<Inventory> getLowStockInventory() {
        return inventoryService.getLowStockInventory();
    }

    @PostMapping("/adjustments")
    public Inventory adjustStock(
            @Valid @RequestBody StockAdjustmentRequest request) {

        return inventoryService.adjustStock(request);
    }
}
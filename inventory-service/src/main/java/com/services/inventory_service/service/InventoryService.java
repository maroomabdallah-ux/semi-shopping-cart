package com.services.inventory_service.service;

import com.services.inventory_service.entity.Inventory;
import com.services.inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public boolean isAvailable(String productName, int quantity) {
        return repository.findByProductName(productName)
                .map(item -> item.getQuantity() >= quantity)
                .orElse(false);
    }

    public Inventory save(Inventory inventory) {
        return repository.save(inventory);
    }
}

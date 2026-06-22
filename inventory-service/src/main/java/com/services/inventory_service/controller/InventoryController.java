package com.services.inventory_service.controller;

import com.services.inventory_service.entity.Inventory;
import com.services.inventory_service.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/check")
    public boolean check(@RequestParam String product, @RequestParam int quantity) {
        return service.isAvailable(product, quantity);
    }
}

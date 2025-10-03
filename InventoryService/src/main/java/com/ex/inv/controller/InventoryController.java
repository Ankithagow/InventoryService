package com.ex.inv.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ex.inv.service.InventoryService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/products/{productId}/inventory")
public class InventoryController {
    private final InventoryService svc;

    public InventoryController(InventoryService svc) { this.svc = svc; }

    @GetMapping
    public ResponseEntity<Integer> getQty(@PathVariable Long productId) {
        return ResponseEntity.ok(svc.getQuantity(productId));
    }

    @PutMapping
    public ResponseEntity<Void> updateQty(@PathVariable Long productId, @RequestParam("delta") int delta) {
        if (delta >= 0) svc.addStock(productId, delta);
        else svc.decrementStock(productId, -delta);
        return ResponseEntity.noContent().build();
    }
}

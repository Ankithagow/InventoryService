package com.ex.inv.service;

import org.springframework.stereotype.Service;

import com.ex.inv.model.Inventory;
import com.ex.inv.repository.InventoryRepository;

@Service
public class InventoryService {
    private final InventoryRepository repo;

    public InventoryService(InventoryRepository repo) {
        this.repo = repo;
    }

    public int getQuantity(Long productId) {
        return repo.findById(productId).map(Inventory::getQuantity).orElse(0);
    }

    public void addStock(Long productId, int qty) {
        Inventory inv = repo.findById(productId).orElse(new Inventory());
        inv.setProductId(productId);
        inv.setQuantity(inv.getQuantity() + qty);
        repo.save(inv);
    }

    public void decrementStock(Long productId, int qty) {
        Inventory inv = repo.findById(productId).orElseThrow();
        if (inv.getQuantity() < qty) throw new RuntimeException("Out of stock");
        inv.setQuantity(inv.getQuantity() - qty);
        repo.save(inv);
    }
}
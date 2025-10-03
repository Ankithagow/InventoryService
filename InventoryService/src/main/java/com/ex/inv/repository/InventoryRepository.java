package com.ex.inv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ex.inv.model.Inventory;
@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
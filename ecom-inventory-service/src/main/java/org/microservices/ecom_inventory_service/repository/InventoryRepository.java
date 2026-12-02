package org.microservices.ecom_inventory_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.microservices.ecom_inventory_service.model.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}

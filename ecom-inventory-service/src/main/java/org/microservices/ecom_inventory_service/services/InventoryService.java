package org.microservices.ecom_inventory_service.services;


import org.microservices.ecom_inventory_service.model.Inventory;
import org.microservices.ecom_inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;


    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Inventory checkStock(Long productId) {

        Optional<Inventory> inventory = inventoryRepository.findById(productId);

        return inventory.get();

//        if(inventory != null && inventory.get().getQuantity() > 0) {
//            return "IN STOCK";
//        }
//
//        return "OUT OF STOCK";

    }

    public String addProduct(Inventory inventory) {
        inventoryRepository.save(inventory);
        return "Product Added";
    }

    public String updateProduct(Inventory inventory) {
        inventoryRepository.save(inventory);
        return "Product Updated";
    }

    public String deleteProduct(Long productId) {
        inventoryRepository.deleteById(productId);
        return "Product Deleted";
    }



}

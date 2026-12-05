package org.microservices.ecom_order_service.service;


import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.microservices.ecom_order_service.client.InventoryClient;
import org.microservices.ecom_order_service.dto.Inventory;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
public class OrderService {

    private final InventoryClient inventoryClient;
    private final RestClient restClient;

    private final InventoryService inventoryService;
    private final DiscoveryClient discoveryClient;

    public OrderService(RestClient restClient, InventoryClient inventoryClient, DiscoveryClient discoveryClient, InventoryService inventoryService) {
        this.restClient = restClient;
        this.inventoryClient = inventoryClient;
        this.discoveryClient = discoveryClient;
        this.inventoryService = inventoryService;
    }


    public String placeOrder(Long productId) {

        Inventory inventory = inventoryService.getInventory(productId).join();
        int quantity = inventory.getQuantity();
        updateInventory(inventory);
//
//       Inventory inventory =  inventoryClient.getInventory(productId);
//       int quantity = inventory.getQuantity();
//       updateInventory(inventory);

       return quantity > 0 ?
               "Order Placed Successfully":
               "Product Out of Stock";
    }



    private void updateInventory(Inventory inventory) {

        inventory.setQuantity(inventory.getQuantity() - 1);
        inventoryClient.updateInventory(inventory);

    }

    }

package org.microservices.ecom_order_service.client;

import org.microservices.ecom_order_service.client.config.InventoryFeignClientConfig;
import org.microservices.ecom_order_service.dto.Inventory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "ecom-inventory-service",
//        url = "http://localhost:8081",
        configuration = InventoryFeignClientConfig.class
)
public interface InventoryClient {

    @GetMapping("/inventory/{productId}")
    Inventory getInventory(@PathVariable Long productId);

    @PostMapping("/inventory")
    String updateInventory(@RequestBody Inventory inventory);

}

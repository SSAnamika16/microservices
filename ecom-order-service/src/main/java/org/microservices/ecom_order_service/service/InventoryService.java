package org.microservices.ecom_order_service.service;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.microservices.ecom_order_service.client.InventoryClient;
import org.microservices.ecom_order_service.dto.Inventory;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryClient inventoryClient;

    public InventoryService(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }


//    @Retryable(
//            retryFor = RuntimeException.class,
//            maxAttempts = 3,
//            backoff = @Backoff(delay = 2000)
//    )
//    @RateLimiter(name = "inventoryService", fallbackMethod = "fallbackMethod")

    @CircuitBreaker(name = "inventoryServiceCircuitBreaker", fallbackMethod = "circuitBreakerFallbackMethod")
    public Inventory getInventory(Long productId) {
        System.out.println("Calling Inventory service for productId: " + productId);
        return inventoryClient.getInventory(productId);
    }




    public Inventory circuitBreakerFallbackMethod(Long productId, Throwable throwable) {
        System.out.println("Fallback Method called for productId: " + productId);
        return new Inventory(productId.toString(), 0);
    }



}

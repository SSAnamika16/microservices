package org.microservices.ecom_order_service.service;


import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.microservices.ecom_order_service.client.InventoryClient;
import org.microservices.ecom_order_service.dto.Inventory;
import org.microservices.ecom_order_service.exception.MyCustomRuntimeException;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.util.List;

@Service
public class OrderService {

    private final InventoryClient inventoryClient;
    private final RestClient restClient;

    private final DiscoveryClient discoveryClient;

    public OrderService(RestClient restClient, InventoryClient inventoryClient, DiscoveryClient discoveryClient) {
        this.restClient = restClient;
        this.inventoryClient = inventoryClient;
        this.discoveryClient = discoveryClient;
    }


    public String placeOrder(Long productId) {
        //TODO: Call inventory service to check stock

        //these all automatically done by our feign client
//       List<ServiceInstance> instances = discoveryClient.getInstances("ecom-inventory-service");
//       ServiceInstance serviceInstance = instances.get(0);
//       URI uri = serviceInstance.getUri();


//        ResponseEntity<Inventory> entity = restClient.get()
//                .uri("http://localhost:8081/inventory/{productId}", productId)
//                .retrieve()
//                .onStatus(HttpStatusCode::is4xxClientError,((request, response) -> {
//                    throw new MyCustomRuntimeException(response.getStatusCode(), response.getHeaders());
//                } ))
//                .toEntity(Inventory.class);



       Inventory inventory =  inventoryClient.getInventory(productId);
       int quantity = inventory.getQuantity();
       updateInventory(inventory);

       return quantity > 0 ?
               "Order Placed Successfully":
               "Product Out of Stock";



//        System.out.println(entity.getStatusCode());
//        return "IN STOCKE".equals(entity.getBody()) ?
//        //exchange example for understanding purpose
//        Object exchange = restClient.get()
//                        .uri("http://localhost:8081/inventory/{productId}", productId)
//                                .exchange((((clientRequest, clientResponse) -> {
//                                    if(clientResponse.getStatusCode().is4xxClientError()) {
//                                        throw new MyCustomRuntimeException(clientResponse.getStatusCode(), clientResponse.getHeaders());
//                                    } else {
//                                        return clientResponse.getBody();
//                                    }
//                                })));


     //   updateInventory(entity.getBody());

//        return entity.getBody() != null && entity.getBody().getQuantity() > 0 ?
//                "Order Placed Successfully" :
//                "Product Out of Stock";

    }



    private void updateInventory(Inventory inventory) {

        inventory.setQuantity(inventory.getQuantity() - 1);
        inventoryClient.updateInventory(inventory);

//        restClient.post()
//                .uri("http://localhost:8081/inventory")
//                .body(inventory)
//                .retrieve()
//                .toBodilessEntity();

    }



//    private void updateInventory(Inventory inventory) {
//
//        inventory.setQuantity(inventory.getQuantity() - 1);
//        restClient.post()
//                .uri("http://localhost:8081/inventory")
//                .body(inventory)
//                .retrieve()
//                .toBodilessEntity();
//
//    }





//
//    public String placeOrder(String productId) {
//        //TODO: Call inventory service to check stock
//
//
//        String response = restClient.get()
//                .uri("http://localhost:8081/inventory/{productId}", productId)
//                .retrieve()
//                .body(String.class);
//
//        return "IN STOCKE".equals(response) ?
//                "Order Placed Successfully" :
//                "Product Out of Stock";
//
//    }


//        String response = restTemplate.getClass(
//                "http://localhost:8081/inventory/" + productId,
//                String.class
//        );
//        return "IN STOCK".equals(response)?
//                "Order Placed Successfully" :
//                "Order not placed successfully";
//
////        return "order placed";
//    }


    }

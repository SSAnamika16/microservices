package org.microservices.ecom_order_service.service;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrderService {

    private final RestClient restClient;

    public OrderService(RestClient restClient) {
        this.restClient = restClient;
    }


    public String placeOrder(String productId) {
        //TODO: Call inventory service to check stock


        ResponseEntity<String> entity = restClient.get()
                .uri("http://localhost:8081/inventory/{productId}", productId)
                .retrieve()
                .toEntity(String.class);

        System.out.println(entity.getStatusCode());
        return "IN STOCKE".equals(entity.getBody()) ?
                "Order Placed Successfully" :
                "Product Out of Stock";

    }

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

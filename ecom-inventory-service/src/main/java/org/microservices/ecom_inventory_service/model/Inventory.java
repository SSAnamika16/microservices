package org.microservices.ecom_inventory_service.entity;


import jakarta.persistence.Entity;
import org.springframework.data.annotation.Id;

@Entity
public class Inventory {

    @Id
    private Long productId;

    private int quantity;

    public Inventory() {

    }

    public Inventory(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}

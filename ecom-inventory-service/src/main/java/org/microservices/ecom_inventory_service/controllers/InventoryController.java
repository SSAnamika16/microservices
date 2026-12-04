package org.microservices.ecom_inventory_service.controllers;




import org.microservices.ecom_inventory_service.model.Inventory;
import org.microservices.ecom_inventory_service.services.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;


    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public Inventory checkInventory(@PathVariable Long productId) throws Exception {
//        Thread.sleep(15000);
        throw new Exception("Inventory Service is down");
//        return inventoryService.checkStock(productId);

//        return productId.equals("1") ? "IN STOCK" : "OUT OF STOCK";
    }

    @PostMapping
    public String addProduct(@RequestBody Inventory inventory) {
        return inventoryService.addProduct(inventory);
    }

    @PutMapping()
    public String updateProduct(@RequestBody Inventory inventory) {
        return inventoryService.updateProduct(inventory);
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable Long productId) {
        return inventoryService.deleteProduct(productId);
    }


}

package app.product.ex01.service;

import app.product.ex01.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAll();
    
    Product getById(Long id);
    
    void stockIn(String sku, Integer quantity);
    
    void stockOut(String sku, Integer quantity);
    
    ProductInventoryResponse inspectInventory();
    
    void deleteProduct(Long id);
    
    public record ProductInventoryResponse(Integer totalQuantity, Double totalValue) {
    }
}

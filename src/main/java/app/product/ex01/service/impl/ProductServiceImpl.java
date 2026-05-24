package app.product.ex01.service.impl;

import app.product.ex01.model.entity.Product;
import app.product.ex01.repository.ProductRepository;
import app.product.ex01.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public void stockIn(String sku, Integer quantity) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Sản phẩm với SKU: " + sku + " không tồn tại"));
        productRepository.increaseQuantity(sku, quantity);
    }

    @Override
    public void stockOut(String sku, Integer quantity) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Sản phẩm với SKU: " + sku + " không tồn tại"));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Số lượng xuất kho (" + quantity + ") vượt quá số lượng hiện có (" + product.getQuantity() + ")");
        }

        productRepository.decreaseQuantity(sku, quantity);
    }

    @Override
    public ProductInventoryResponse inspectInventory() {
        List<Product> products = productRepository.findAll();
        Integer totalQuantity = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();
        Double totalValue = products.stream()
                .mapToDouble(p -> p.getQuantity() * p.getPrice())
                .sum();
        return new ProductInventoryResponse(totalQuantity, totalValue);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}


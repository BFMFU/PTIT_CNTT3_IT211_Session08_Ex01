package app.product.ex01.controller;

import app.product.ex01.model.dto.RequestProduct;
import app.product.ex01.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/stock-in")
    public ResponseEntity<?> stockIn(@Valid @RequestBody RequestProduct request) {
        try {
            productService.stockIn(request.getSku(), request.getQuantity());
            return ResponseEntity.ok(new ApiResponse(true, "Nhập kho thành công"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PostMapping("/stock-out")
    public ResponseEntity<?> stockOut(@Valid @RequestBody RequestProduct request) {
        try {
            productService.stockOut(request.getSku(), request.getQuantity());
            return ResponseEntity.ok(new ApiResponse(true, "Xuất kho thành công"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/inspect")
    public ResponseEntity<?> inspectInventory() {
        try {
            ProductService.ProductInventoryResponse response = productService.inspectInventory();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok(new ApiResponse(true, "Xóa sản phẩm thành công"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    public record ApiResponse(boolean success, String message) {
    }
}

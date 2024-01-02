package kamol.code.backend.controller;

import kamol.code.backend.entity.Product;
import kamol.code.backend.entity.User;
import kamol.code.backend.entity.enums.Role;
import kamol.code.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/{categoryId}")
    public Product create(@PathVariable Long categoryId, @RequestBody Product product) {
        User currentUser = mockCurrentUserUser();
        return productService.createProduct(product, categoryId, currentUser);
    }

    @GetMapping("/my")
    public List<Product> getProducts() {
        User currentUser = mockCurrentUserUser();
        return productService.getProducts(currentUser);
    }

    @DeleteMapping("/{productId}")
    public void deleteProduct(@PathVariable Long productId) {
        User currentUser = mockCurrentUserUser();
        productService.deleteProduct(productId, currentUser);
    }

    private User mockCurrentUserUser() {
        return User.builder()
                .id(2L)
                .username("user1")
                .role(Role.USER)
                .build();
    }
}

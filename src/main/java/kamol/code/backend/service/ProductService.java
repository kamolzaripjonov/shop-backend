package kamol.code.backend.service;

import jakarta.transaction.Transactional;
import kamol.code.backend.entity.Category;
import kamol.code.backend.entity.Product;
import kamol.code.backend.entity.User;
import kamol.code.backend.entity.enums.Role;
import kamol.code.backend.exception.PermissionDeniedException;
import kamol.code.backend.repository.CategoryRepository;
import kamol.code.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public Product createProduct(Product product, Long categoryId, User currentUser) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);
        product.setCreatedBy(currentUser);

        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProducts(User currentUser) {
        return productRepository.findByCreatedBy(currentUser);
    }

    @Transactional
    public Product updateProduct(Long productId, Product updatedProduct, User currentUser) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if (product.getCreatedBy().equals(currentUser) ||
                currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.DIRECTOR) {

            product.setName(updatedProduct.getName());
            product.setPrice(updatedProduct.getPrice());
            return productRepository.save(product);
        }
        throw new PermissionDeniedException("You don't have permission to update this product");
    }

    @Transactional
    public void deleteProduct(Long productId, User currentUser) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if (product.getCreatedBy().equals(currentUser) ||
                currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.DIRECTOR) {
            productRepository.delete(product);
        } else {
            throw new PermissionDeniedException("You don't have permission to delete this product");
        }
    }
}

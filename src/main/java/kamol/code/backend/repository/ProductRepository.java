package kamol.code.backend.repository;

import kamol.code.backend.entity.Product;
import kamol.code.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCreatedById(Long userId);
    List<Product> findByCreatedBy(User createdBy);
}

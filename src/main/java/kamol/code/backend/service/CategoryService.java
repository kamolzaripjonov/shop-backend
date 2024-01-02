package kamol.code.backend.service;

import jakarta.transaction.Transactional;
import kamol.code.backend.entity.Category;
import kamol.code.backend.entity.User;
import kamol.code.backend.entity.enums.Role;
import kamol.code.backend.exception.PermissionDeniedException;
import kamol.code.backend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional
    public Category createCategory(Category category, User user) {
        if (user.getRole() == Role.ADMIN || user.getRole() == Role.DIRECTOR) {
            category.setCreatedBy(user);
            return categoryRepository.save(category);
        }
        throw new PermissionDeniedException("Only ADMIN or DIRECTOR can create category");
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }
}

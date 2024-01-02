package kamol.code.backend.controller;

import kamol.code.backend.entity.Category;
import kamol.code.backend.entity.User;
import kamol.code.backend.entity.enums.Role;
import kamol.code.backend.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public Category create(@RequestBody Category category) {
        User currentUser = mockCurrentUserAdmin();
        return categoryService.createCategory(category, currentUser);
    }

    @GetMapping
    public List<Category> getAll() {
        return categoryService.getAll();
    }

    private User mockCurrentUserAdmin() {
        return User.builder()
                .id(1L)
                .username("admin")
                .role(Role.ADMIN)
                .build();
    }
}

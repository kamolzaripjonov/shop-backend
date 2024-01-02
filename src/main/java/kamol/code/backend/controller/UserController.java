package kamol.code.backend.controller;

import kamol.code.backend.entity.Category;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/online-shop")
public class UserController {
    @PostMapping("/create")
    public Category save(@RequestBody Category category) {
        return category;
    }

    @GetMapping("/list")
    public List<Category> findAll() {
        return null;
    }

    @PutMapping("/{id}")
    public Category update(@RequestBody Category category) {
        return category;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
    }
}
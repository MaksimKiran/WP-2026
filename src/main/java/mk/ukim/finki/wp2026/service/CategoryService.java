package mk.ukim.finki.wp2026.service;

import mk.ukim.finki.wp2026.model.Category;

import java.util.List;

public interface CategoryService {
    List<Category> listCategories();
    Category create(String name, String description);
    Category update(Long id, String name, String description);
    void delete(Long id);
    List<Category> searchCategories(String text);
    Category findById(Long id);
}

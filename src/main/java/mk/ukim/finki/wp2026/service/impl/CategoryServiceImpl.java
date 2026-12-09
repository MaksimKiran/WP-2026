package mk.ukim.finki.wp2026.service.impl;

import mk.ukim.finki.wp2026.model.Category;
import mk.ukim.finki.wp2026.model.exceptions.CategoryNotFoundException;
import mk.ukim.finki.wp2026.model.exceptions.InvalidArgumentsException;
import mk.ukim.finki.wp2026.repository.CategoryRepository;
import mk.ukim.finki.wp2026.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category findById(Long id) {
        return this.categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    @Override
    public Category create(String name, String description) {
        if (name == null || description == null || name.isBlank() || description.isBlank()) {
            throw new InvalidArgumentsException();
        }
        return categoryRepository.save(new Category(name, description));
    }

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category update(Long id, String name, String description) {
        if (name == null || name.isBlank() || description == null || description.isBlank()) {
            throw new InvalidArgumentsException();
        }
        Category category = findById(id);
        category.setName(name);
        category.setDescription(description);

        return categoryRepository.save(category);
    }

    @Override
    public void delete(Long id) {
        this.categoryRepository.delete(id);
    }

    @Override
    public List<Category> searchCategories(String text) {
        return categoryRepository.search(text);
    }
}

package com.example.ExpenseTracker.service;

import com.example.ExpenseTracker.entity.Category;
import com.example.ExpenseTracker.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // Create Category
    public Category createCategory(Category category) {

        if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
            throw new RuntimeException("Category already exists");
        }

        return categoryRepository.save(category);
    }

    // Get All Categories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Get Category by ID
    public Category getCategoryById(String id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    // Update Category
    public Category updateCategory(String id, Category updatedCategory) {

        Category category = getCategoryById(id);

        category.setName(updatedCategory.getName());

        return categoryRepository.save(category);
    }

    // Delete Category
    public void deleteCategory(String id) {
        categoryRepository.deleteById(id);
    }
}

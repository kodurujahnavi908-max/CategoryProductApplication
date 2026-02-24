package com.application.CategoryProduct.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.application.CategoryProduct.entity.Category;
import com.application.CategoryProduct.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository repository;

    // CREATE
    public Category saveCategory(Category category) {
        return repository.save(category);
    }

    // READ ALL
    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    // READ BY ID
    public Category getCategoryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Category updateCategory(Long id, Category category) {
        Category existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(category.getName());
            existing.setDescription(category.getDescription());
            return repository.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteCategory(Long id) {
        repository.deleteById(id);
    }
}
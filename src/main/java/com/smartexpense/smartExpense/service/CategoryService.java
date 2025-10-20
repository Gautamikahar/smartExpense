package com.smartexpense.smartExpense.service;

import com.smartexpense.smartExpense.model.Category;
import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    Category saveCategory(Category category);
    void deleteCategory(Long id);
}


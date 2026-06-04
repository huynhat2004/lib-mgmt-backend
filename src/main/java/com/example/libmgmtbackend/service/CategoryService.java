package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.entity.Category;
import com.example.libmgmtbackend.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepository;

    @jakarta.annotation.PostConstruct
    public void seedCategories() {
        if (categoryRepository.count() == 0) {
            String[] defaultCategories = {"Kỹ năng sống", "Văn học", "Khoa học", "Kinh tế"};
            for (String name : defaultCategories) {
                Category cat = new Category();
                cat.setName(name);
                categoryRepository.save(cat);
            }
        }
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
}

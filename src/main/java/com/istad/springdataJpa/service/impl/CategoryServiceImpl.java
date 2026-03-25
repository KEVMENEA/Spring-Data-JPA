package com.istad.springdataJpa.service.impl;

import com.istad.springdataJpa.domain.Category;
import com.istad.springdataJpa.repository.CategoryRepository;
import com.istad.springdataJpa.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public Category create(Category category) {
        return categoryRepository.save(category);
    }
}

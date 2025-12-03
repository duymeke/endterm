package com.duymeke.endterm.services.impl;


import com.duymeke.endterm.dto.CategoryDto;
import com.duymeke.endterm.dto.SellerDto;
import com.duymeke.endterm.mappers.CategoryMapper;
import com.duymeke.endterm.models.CategoryEntity;
import com.duymeke.endterm.models.SellerEntity;
import com.duymeke.endterm.repositories.CategoryRepository;
import com.duymeke.endterm.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private CategoryMapper categoryMapper;



    @Override
    public List<CategoryDto> getAllCategories() {
        return categoryMapper.toDtoList(categoryRepository.findAll());
    }

    @Override
    public CategoryDto getCategoryById(Long id) {
        return  categoryMapper.toDto(categoryRepository.findById(id).orElse(null));
    }



    public CategoryDto createCategory(CategoryDto dto) {
        if (Objects.isNull(dto)) return null;

        CategoryEntity saved = categoryRepository.save(categoryMapper.toEntity(dto));
        return categoryMapper.toDto(saved);
    }


    public CategoryDto updateCategory(Long id, CategoryDto dto) {

        CategoryDto old = getCategoryById(id);

        if (Objects.isNull(old) || Objects.isNull(dto)) {
            return null;
        }

        old.setNameDto(dto.getNameDto());



        return categoryMapper.toDto(categoryRepository.save(categoryMapper.toEntity(old)));


    }


    public boolean deleteCategory(Long id) {
        categoryRepository.deleteById(id);
        CategoryEntity categoryEntity = categoryRepository.findById(id).orElse(null);

        if (Objects.isNull(categoryEntity)) {
            return true;
        }

        return false;
    }
}

package com.duymeke.endterm.services;


import com.duymeke.endterm.dto.CategoryDto;
import com.duymeke.endterm.dto.SellerDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class CategoryServiceTest {

    @Autowired
    private CategoryService service;



    @Test
    void getAllTest() {
        List<CategoryDto> dtos = service.getAllCategories();

        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());

        for ( CategoryDto dto : dtos) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDto());

        }
    }

    @Test
    void getByIdTest() {

        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllCategories().size());
        Long someIndex = service.getAllCategories().get(randomIndex).getId();


        CategoryDto dto = service.getCategoryById(someIndex);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDto());



        CategoryDto check = service.getCategoryById(-1L);
        Assertions.assertNull(check);

    }

    @Test
    void addTest() {

        CategoryDto dto = new CategoryDto();
        dto.setNameDto("testsell");
        CategoryDto saved = service.createCategory(dto);


        Assertions.assertNotNull(saved);
        Assertions.assertNotNull(saved.getId());
        Assertions.assertNotNull(saved.getNameDto());



        CategoryDto savedTest = service.getCategoryById(saved.getId());

        Assertions.assertNotNull(savedTest);
        Assertions.assertNotNull(savedTest.getId());
        Assertions.assertNotNull(savedTest.getNameDto());


        Assertions.assertEquals(savedTest.getId(), saved.getId());
        Assertions.assertEquals(savedTest.getNameDto(), saved.getNameDto());


    }


    @Test
    void updateTest() {
        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllCategories().size());
        Long someIndex = service.getAllCategories().get(randomIndex).getId();

        CategoryDto current = service.getCategoryById(someIndex);

        CategoryDto newCategory = new CategoryDto(someIndex, "Categ Test");

        CategoryDto updated = service.updateCategory(someIndex, newCategory);

        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getNameDto());



        CategoryDto updatedTest = service.getCategoryById(someIndex);

        Assertions.assertNotNull(updatedTest);
        Assertions.assertNotNull(updatedTest.getId());
        Assertions.assertNotNull(updatedTest.getNameDto());


        Assertions.assertEquals(updated.getId(), updatedTest.getId());
        Assertions.assertEquals(updated.getNameDto(), updatedTest.getNameDto());

    }

    @Test
    void deleteTest() {

        int before = service.getAllCategories().size();

        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllCategories().size());
        Long someIndex = service.getAllCategories().get(randomIndex).getId();

        boolean deleted = service.deleteCategory(someIndex);
        Assertions.assertTrue(deleted);

        CategoryDto deletedTest = service.getCategoryById(someIndex);
        Assertions.assertNull(deletedTest);

        int after = service.getAllCategories().size();

        Assertions.assertEquals(before - 1, after);

    }
}

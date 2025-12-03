package com.duymeke.endterm.services;


import com.duymeke.endterm.dto.CategoryDto;
import com.duymeke.endterm.dto.ProductDto;
import com.duymeke.endterm.dto.SellerDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class ProductServiceTest {

    @Autowired
    private ProductService service;

    @Autowired
    private SellerService sellerService;

    @Autowired
    private CategoryService categoryService;



    @Test
    void getAllTest() {
        List<ProductDto> dtos = service.getAllProducts();

        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());

        for ( ProductDto dto : dtos) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDto());
            Assertions.assertNotNull(dto.getDescriptionDto());
            Assertions.assertNotNull(dto.getSellerDto());
            Assertions.assertNotNull(dto.getCategoriesDto());
        }
    }

    @Test
    void getByIdTest() {

        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllProducts().size());
        Long someIndex = service.getAllProducts().get(randomIndex).getId();


        ProductDto dto = service.getProductById(someIndex);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDto());
        Assertions.assertNotNull(dto.getDescriptionDto());
        Assertions.assertNotNull(dto.getSellerDto());
        Assertions.assertNotNull(dto.getCategoriesDto());


        ProductDto check = service.getProductById(-1L);
        Assertions.assertNull(check);

    }

    @Test
    void addTest() {

        SellerDto sellerDto = new SellerDto();
        sellerDto.setNameDto("testsell");
        sellerDto.setNameDto("testsellnum");
        SellerDto savedSeller = sellerService.createSeller(sellerDto);

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setNameDto("testcat");
        CategoryDto savedCategory = categoryService.createCategory(categoryDto);

        ProductDto productDto = new ProductDto();
        productDto.setNameDto("test");
        productDto.setDescriptionDto("test desc");
        productDto.setSellerDto(savedSeller);
        productDto.setCategoriesDto(List.of(savedCategory));
        ProductDto savedProduct = service.createProduct(productDto);

        Assertions.assertNotNull(savedProduct);
        Assertions.assertNotNull(savedProduct.getId());
        Assertions.assertNotNull(savedProduct.getNameDto());
        Assertions.assertNotNull(savedProduct.getDescriptionDto());
        Assertions.assertNotNull(savedProduct.getSellerDto());
        Assertions.assertNotNull(savedProduct.getCategoriesDto());

        ProductDto savedTest = service.getProductById(savedProduct.getId());

        Assertions.assertNotNull(savedTest);
        Assertions.assertNotNull(savedTest.getId());
        Assertions.assertNotNull(savedTest.getNameDto());
        Assertions.assertNotNull(savedTest.getDescriptionDto());
        Assertions.assertNotNull(savedTest.getSellerDto());
        Assertions.assertNotNull(savedTest.getCategoriesDto());

        Assertions.assertEquals(savedTest.getId(), savedProduct.getId());
        Assertions.assertEquals(savedTest.getNameDto(), savedProduct.getNameDto());
        Assertions.assertEquals(savedTest.getDescriptionDto(), savedProduct.getDescriptionDto());

        Assertions.assertEquals(savedTest.getSellerDto().getId(), savedProduct.getSellerDto().getId());
        Assertions.assertEquals(savedTest.getSellerDto().getNameDto(), savedProduct.getSellerDto().getNameDto());
        Assertions.assertEquals(savedTest.getSellerDto().getNumberDto(), savedProduct.getSellerDto().getNumberDto());

        for ( int i = 0; i < savedTest.getCategoriesDto().size(); i++) {
            Assertions.assertEquals(savedTest.getCategoriesDto().get(i).getId(), savedProduct.getCategoriesDto().get(i).getId());
            Assertions.assertEquals(savedTest.getCategoriesDto().get(i).getNameDto(), savedProduct.getCategoriesDto().get(i).getNameDto());
        }

    }

    @Test
    void updateTest() {
        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllProducts().size());
        Long someIndex = service.getAllProducts().get(randomIndex).getId();

        ProductDto current = service.getProductById(someIndex);

        ProductDto newProduct = new ProductDto(someIndex, "Product Test", "Test desc updtaed", current.getSellerDto(), current.getCategoriesDto());

        ProductDto updated = service.updateProduct(someIndex, newProduct);

        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getNameDto());
        Assertions.assertNotNull(updated.getDescriptionDto());
        Assertions.assertNotNull(updated.getSellerDto());
        Assertions.assertNotNull(updated.getCategoriesDto());

        ProductDto updatedTest = service.getProductById(someIndex);

        Assertions.assertNotNull(updatedTest);
        Assertions.assertNotNull(updatedTest.getId());
        Assertions.assertNotNull(updatedTest.getNameDto());
        Assertions.assertNotNull(updatedTest.getDescriptionDto());
        Assertions.assertNotNull(updatedTest.getSellerDto());
        Assertions.assertNotNull(updatedTest.getCategoriesDto());

        Assertions.assertEquals(updated.getId(), updatedTest.getId());
        Assertions.assertEquals(updated.getNameDto(), updatedTest.getNameDto());
        Assertions.assertEquals(updated.getDescriptionDto(), updatedTest.getDescriptionDto());

        Assertions.assertEquals(updated.getSellerDto().getId(), updatedTest.getSellerDto().getId());
        Assertions.assertEquals(updated.getSellerDto().getNameDto(), updatedTest.getSellerDto().getNameDto());
        Assertions.assertEquals(updated.getSellerDto().getNumberDto(), updatedTest.getSellerDto().getNumberDto());
        for ( int i = 0; i < updatedTest.getCategoriesDto().size(); i++) {
            Assertions.assertEquals(updated.getCategoriesDto().get(i).getId(), updatedTest.getCategoriesDto().get(i).getId());
            Assertions.assertEquals(updated.getCategoriesDto().get(i).getNameDto(), updatedTest.getCategoriesDto().get(i).getNameDto());
        }


    }

    @Test
    void deleteTest() {

        int before = service.getAllProducts().size();

        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllProducts().size());
        Long someIndex = service.getAllProducts().get(randomIndex).getId();

        boolean deleted = service.deleteProduct(someIndex);
        Assertions.assertTrue(deleted);

        ProductDto deletedTest = service.getProductById(someIndex);
        Assertions.assertNull(deletedTest);

        int after = service.getAllProducts().size();

        Assertions.assertEquals(before - 1, after);

    }

}

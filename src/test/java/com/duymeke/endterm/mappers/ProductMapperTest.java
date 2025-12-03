package com.duymeke.endterm.mappers;


import com.duymeke.endterm.dto.CategoryDto;
import com.duymeke.endterm.dto.ProductDto;
import com.duymeke.endterm.dto.SellerDto;
import com.duymeke.endterm.models.CategoryEntity;
import com.duymeke.endterm.models.ProductEntity;
import com.duymeke.endterm.models.SellerEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class ProductMapperTest {

    @Autowired
    private ProductMapper mapper;

    @Test
    void convertEntityToDtoTest() {
        CategoryEntity categoryEntity = new CategoryEntity(1L, "Cat");
        SellerEntity sellerEntity = new SellerEntity(1L, "seller", "test");
        ProductEntity entity = new ProductEntity(1L, "Title", "Desc", sellerEntity, List.of(categoryEntity));


        ProductDto dto = mapper.toDto(entity);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDto());
        Assertions.assertNotNull(dto.getDescriptionDto());
        Assertions.assertNotNull(dto.getSellerDto());
        Assertions.assertNotNull(dto.getCategoriesDto());

        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getNameDto(), entity.getName());
        Assertions.assertEquals(dto.getDescriptionDto(), entity.getDescription());

        Assertions.assertEquals(dto.getSellerDto().getId(), entity.getSeller().getId());
        Assertions.assertEquals(dto.getSellerDto().getNameDto(), entity.getSeller().getName());
        Assertions.assertEquals(dto.getSellerDto().getNumberDto(), entity.getSeller().getNumber());


        Assertions.assertEquals(dto.getCategoriesDto().size(), entity.getCategories().size());
        for (int i = 0; i < dto.getCategoriesDto().size(); i ++) {
            Assertions.assertEquals(dto.getCategoriesDto().get(i).getId(), entity.getCategories().get(i).getId());
            Assertions.assertEquals(dto.getCategoriesDto().get(i).getNameDto(), entity.getCategories().get(i).getName());
        }

    }

    @Test
    void convertDtoToEntityTest() {
        CategoryDto categoryDto = new CategoryDto(1L, "Cat");
        SellerDto sellerDto = new SellerDto(1L, "seller", "test");
        ProductDto dto = new ProductDto(1L, "Title", "Desc", sellerDto, List.of(categoryDto));


        ProductEntity entity = mapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertNotNull(entity.getId());
        Assertions.assertNotNull(entity.getName());
        Assertions.assertNotNull(entity.getDescription());
        Assertions.assertNotNull(entity.getSeller());
        Assertions.assertNotNull(entity.getCategories());


        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getNameDto(), entity.getName());
        Assertions.assertEquals(dto.getDescriptionDto(), entity.getDescription());

        Assertions.assertEquals(dto.getSellerDto().getId(), entity.getSeller().getId());
        Assertions.assertEquals(dto.getSellerDto().getNameDto(), entity.getSeller().getName());
        Assertions.assertEquals(dto.getSellerDto().getNumberDto(), entity.getSeller().getNumber());


        Assertions.assertEquals(dto.getCategoriesDto().size(), entity.getCategories().size());
        for (int i = 0; i < entity.getCategories().size(); i ++) {
            Assertions.assertEquals(dto.getCategoriesDto().get(i).getId(), entity.getCategories().get(i).getId());
            Assertions.assertEquals(dto.getCategoriesDto().get(i).getNameDto(), entity.getCategories().get(i).getName());
        }

    }


    @Test
    void convertEntityListToDtoList() {
        CategoryEntity categoryEntity = new CategoryEntity(1L, "Cat");
        SellerEntity sellerEntity = new SellerEntity(1L, "seller", "test");


        List<ProductEntity> entities = new ArrayList<>();
        entities.add(new ProductEntity(1L, "Test1", "desc1", sellerEntity, List.of(categoryEntity)));
        entities.add(new ProductEntity(2L, "Test2", "desc2", sellerEntity, List.of(categoryEntity)));
        entities.add(new ProductEntity(3L, "Test3", "desc3", sellerEntity, List.of(categoryEntity)));

        List<ProductDto> dtos = mapper.toDtoList(entities);

        Assertions.assertNotNull(dtos);
        Assertions.assertEquals(dtos.size(), entities.size());

        for (int i = 0; i < dtos.size(); i++) {
            ProductEntity entity = entities.get(i);
            ProductDto dto = dtos.get(i);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDto());
            Assertions.assertNotNull(dto.getDescriptionDto());
            Assertions.assertNotNull(dto.getSellerDto());
            Assertions.assertNotNull(dto.getCategoriesDto());

            Assertions.assertEquals(entity.getId(), dto.getId());
            Assertions.assertEquals(entity.getName(), dto.getNameDto());
            Assertions.assertEquals(entity.getDescription(), dto.getDescriptionDto());

            Assertions.assertEquals(entity.getSeller().getId(), dto.getSellerDto().getId());
            Assertions.assertEquals(entity.getSeller().getName(), dto.getSellerDto().getNameDto());
            Assertions.assertEquals(entity.getSeller().getNumber(), dto.getSellerDto().getNumberDto());

            Assertions.assertEquals(dto.getCategoriesDto().size(), entity.getCategories().size());
            for ( int j = 0; j < dto.getCategoriesDto().size(); j++) {
                Assertions.assertEquals(dto.getCategoriesDto().get(j).getId(), entity.getCategories().get(j).getId());
                Assertions.assertEquals(dto.getCategoriesDto().get(j).getNameDto(), entity.getCategories().get(j).getName());
            }
        }






    }
}

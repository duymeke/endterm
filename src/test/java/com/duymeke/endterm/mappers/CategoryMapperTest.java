package com.duymeke.endterm.mappers;

import com.duymeke.endterm.dto.CategoryDto;
import com.duymeke.endterm.dto.SellerDto;
import com.duymeke.endterm.models.CategoryEntity;
import com.duymeke.endterm.models.SellerEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class CategoryMapperTest {



    @Autowired
    private CategoryMapper mapper;

    @Test
    void convertEntityToDtoTest() {

        CategoryEntity entity = new CategoryEntity(1L, "category");

        CategoryDto dto = mapper.toDto(entity);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDto());



        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getNameDto(), entity.getName());



    }

    @Test
    void convertDtoToEntityTest() {

        CategoryDto dto = new CategoryDto(1L, "seller");



        CategoryEntity entity = mapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertNotNull(entity.getId());
        Assertions.assertNotNull(entity.getName());




        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getNameDto(), entity.getName());


    }


    @Test
    void convertEntityListToDtoList() {


        List<CategoryEntity> entities = new ArrayList<>();
        entities.add(new CategoryEntity(1L, "Test1"));
        entities.add(new CategoryEntity(2L, "Test2"));
        entities.add(new CategoryEntity(3L, "Test3"));

        List<CategoryDto> dtos = mapper.toDtoList(entities);

        Assertions.assertNotNull(dtos);
        Assertions.assertEquals(dtos.size(), entities.size());

        for (int i = 0; i < dtos.size(); i++) {
            CategoryEntity entity = entities.get(i);
            CategoryDto dto = dtos.get(i);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDto());



            Assertions.assertEquals(entity.getId(), dto.getId());
            Assertions.assertEquals(entity.getName(), dto.getNameDto());

        }






    }
}

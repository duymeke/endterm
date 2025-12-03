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
public class SellerMapperTest {


    @Autowired
    private SellerMapper mapper;

    @Test
    void convertEntityToDtoTest() {

        SellerEntity entity = new SellerEntity(1L, "seller", "test");

        SellerDto dto = mapper.toDto(entity);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDto());
        Assertions.assertNotNull(dto.getNumberDto());


        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getNameDto(), entity.getName());
        Assertions.assertEquals(dto.getNumberDto(), entity.getNumber());


    }

    @Test
    void convertDtoToEntityTest() {

        SellerDto dto = new SellerDto(1L, "seller", "test");



        SellerEntity entity = mapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertNotNull(entity.getId());
        Assertions.assertNotNull(entity.getName());
        Assertions.assertNotNull(entity.getNumber());



        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getNameDto(), entity.getName());
        Assertions.assertEquals(dto.getNumberDto(), entity.getNumber());

    }


    @Test
    void convertEntityListToDtoList() {


        List<SellerEntity> entities = new ArrayList<>();
        entities.add(new SellerEntity(1L, "Test1", "desc1"));
        entities.add(new SellerEntity(2L, "Test2", "desc2"));
        entities.add(new SellerEntity(3L, "Test3", "desc3"));

        List<SellerDto> dtos = mapper.toDtoList(entities);

        Assertions.assertNotNull(dtos);
        Assertions.assertEquals(dtos.size(), entities.size());

        for (int i = 0; i < dtos.size(); i++) {
            SellerEntity entity = entities.get(i);
            SellerDto dto = dtos.get(i);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDto());
            Assertions.assertNotNull(dto.getNumberDto());


            Assertions.assertEquals(entity.getId(), dto.getId());
            Assertions.assertEquals(entity.getName(), dto.getNameDto());
            Assertions.assertEquals(entity.getNumber(), dto.getNumberDto());

        }

    }
}

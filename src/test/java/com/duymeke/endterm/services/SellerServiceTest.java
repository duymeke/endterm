package com.duymeke.endterm.services;


import com.duymeke.endterm.dto.SellerDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class SellerServiceTest {

    @Autowired
    private SellerService service;



    @Test
    void getAllTest() {
        List<SellerDto> dtos = service.getAllSellers();

        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());

        for ( SellerDto dto : dtos) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDto());

        }
    }

    @Test
    void getByIdTest() {

        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllSellers().size());
        Long someIndex = service.getAllSellers().get(randomIndex).getId();


        SellerDto dto = service.getSellerById(someIndex);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDto());
        Assertions.assertNotNull(dto.getNumberDto());


        SellerDto check = service.getSellerById(-1L);
        Assertions.assertNull(check);

    }

    @Test
    void addTest() {

        SellerDto sellerDto = new SellerDto();
        sellerDto.setNameDto("testsell");
        sellerDto.setNumberDto("testsellnum");
        SellerDto savedSeller = service.createSeller(sellerDto);


        Assertions.assertNotNull(savedSeller);
        Assertions.assertNotNull(savedSeller.getId());
        Assertions.assertNotNull(savedSeller.getNameDto());
        Assertions.assertNotNull(savedSeller.getNumberDto());



        SellerDto savedTest = service.getSellerById(savedSeller.getId());

        Assertions.assertNotNull(savedTest);
        Assertions.assertNotNull(savedTest.getId());
        Assertions.assertNotNull(savedTest.getNameDto());
        Assertions.assertNotNull(savedTest.getNumberDto());

        Assertions.assertEquals(savedTest.getId(), savedSeller.getId());
        Assertions.assertEquals(savedTest.getNameDto(), savedSeller.getNameDto());
        Assertions.assertEquals(savedTest.getNumberDto(), savedSeller.getNumberDto());

    }


    @Test
    void updateTest() {
        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllSellers().size());
        Long someIndex = service.getAllSellers().get(randomIndex).getId();

        SellerDto current = service.getSellerById(someIndex);

        SellerDto newSeller = new SellerDto(someIndex, "Seller Test", "seller number");

        SellerDto updated = service.updateSeller(someIndex, newSeller);

        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getNameDto());
        Assertions.assertNotNull(updated.getNumberDto());


        SellerDto updatedTest = service.getSellerById(someIndex);

        Assertions.assertNotNull(updatedTest);
        Assertions.assertNotNull(updatedTest.getId());
        Assertions.assertNotNull(updatedTest.getNameDto());
        Assertions.assertNotNull(updatedTest.getNumberDto());

        Assertions.assertEquals(updated.getId(), updatedTest.getId());
        Assertions.assertEquals(updated.getNameDto(), updatedTest.getNameDto());
        Assertions.assertEquals(updated.getNumberDto(), updatedTest.getNumberDto());

    }

    @Test
    void deleteTest() {

        int before = service.getAllSellers().size();

        Random random = new Random();
        int randomIndex = random.nextInt(service.getAllSellers().size());
        Long someIndex = service.getAllSellers().get(randomIndex).getId();

        boolean deleted = service.deleteSeller(someIndex);
        Assertions.assertTrue(deleted);

        SellerDto deletedTest = service.getSellerById(someIndex);
        Assertions.assertNull(deletedTest);

        int after = service.getAllSellers().size();

        Assertions.assertEquals(before - 1, after);

    }
}

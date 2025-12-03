package com.duymeke.endterm.services.impl;


import com.duymeke.endterm.dto.SellerDto;
import com.duymeke.endterm.mappers.SellerMapper;
import com.duymeke.endterm.models.SellerEntity;
import com.duymeke.endterm.repositories.SellerRepository;
import com.duymeke.endterm.services.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class SellerServiceImpl implements SellerService {

    @Autowired
    private SellerRepository sellerRepository;
    @Autowired
    private SellerMapper sellerMapper;



    @Override
    public List<SellerDto> getAllSellers() {
        return sellerMapper.toDtoList(sellerRepository.findAll());
    }

    @Override
    public SellerDto getSellerById(Long id) {
        return sellerMapper.toDto(sellerRepository.findById(id).orElse(null));
    }

    public SellerDto createSeller(SellerDto dto) {
        if (Objects.isNull(dto)) return null;

        SellerEntity saved = sellerRepository.save(sellerMapper.toEntity(dto));
        return sellerMapper.toDto(saved);
    }


    public SellerDto updateSeller(Long id, SellerDto dto) {

        SellerDto old = getSellerById(id);

        if (Objects.isNull(old) || Objects.isNull(dto)) {
            return null;
        }

        old.setNameDto(dto.getNameDto());
        old.setNumberDto(dto.getNumberDto());


        return sellerMapper.toDto(sellerRepository.save(sellerMapper.toEntity(old)));


    }


    public boolean deleteSeller(Long id) {
        sellerRepository.deleteById(id);
        SellerEntity seller = sellerRepository.findById(id).orElse(null);

        if (Objects.isNull(seller)) {
            return true;
        }

        return false;
    }
}

package com.duymeke.endterm.services.impl;



import com.duymeke.endterm.dto.ProductDto;
import com.duymeke.endterm.dto.SellerDto;
import com.duymeke.endterm.mappers.ProductMapper;
import com.duymeke.endterm.models.ProductEntity;
import com.duymeke.endterm.models.SellerEntity;
import com.duymeke.endterm.repositories.ProductRepository;
import com.duymeke.endterm.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductMapper productMapper;



    @Override
    public List<ProductDto> getAllProducts() {
        return productMapper.toDtoList(productRepository.findAll());
    }

    @Override
    public ProductDto getProductById(Long id) {
        return productMapper.toDto(productRepository.findById(id).orElse(null));
    }

    public ProductDto createProduct(ProductDto dto) {
        if (Objects.isNull(dto)) return null;

        ProductEntity saved = productRepository.save(productMapper.toEntity(dto));
        return productMapper.toDto(saved);
    }


    public ProductDto updateProduct(Long id, ProductDto dto) {

        ProductDto old = getProductById(id);

        if (Objects.isNull(old) || Objects.isNull(dto)) {
            return null;
        }

        old.setNameDto(dto.getNameDto());
        old.setDescriptionDto(dto.getDescriptionDto());
        old.setSellerDto(dto.getSellerDto());
        old.setCategoriesDto(dto.getCategoriesDto());



        return productMapper.toDto(productRepository.save(productMapper.toEntity(old)));


    }


    public boolean deleteProduct(Long id) {
        productRepository.deleteById(id);
        ProductEntity productEntity = productRepository.findById(id).orElse(null);

        if (Objects.isNull(productEntity)) {
            return true;
        }

        return false;
    }
}

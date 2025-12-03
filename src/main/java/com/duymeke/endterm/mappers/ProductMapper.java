package com.duymeke.endterm.mappers;




import com.duymeke.endterm.dto.ProductDto;
import com.duymeke.endterm.models.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {SellerMapper.class, CategoryMapper.class})
public interface ProductMapper {

    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "descriptionDto", source = "description")
    @Mapping(target = "sellerDto", source = "seller")
    @Mapping(target = "categoriesDto", source = "categories")
    ProductDto toDto(ProductEntity entity);

    @Mapping(target = "name", source = "nameDto")
    @Mapping(target = "description", source = "descriptionDto")
    @Mapping(target = "seller", source = "sellerDto")
    @Mapping(target = "categories", source = "categoriesDto")
    ProductEntity toEntity(ProductDto dto);

    List<ProductDto> toDtoList(List<ProductEntity> entities);
}

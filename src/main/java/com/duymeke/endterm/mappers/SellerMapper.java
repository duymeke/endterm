package com.duymeke.endterm.mappers;


import com.duymeke.endterm.dto.SellerDto;
import com.duymeke.endterm.models.SellerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SellerMapper {

    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "numberDto", source = "number")
    SellerDto toDto(SellerEntity entity);

    @Mapping(target = "name", source = "nameDto")
    @Mapping(target = "number", source = "numberDto")
    SellerEntity toEntity(SellerDto dto);

    List<SellerDto> toDtoList(List<SellerEntity> entities);
}

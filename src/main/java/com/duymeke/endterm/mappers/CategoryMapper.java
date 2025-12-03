package com.duymeke.endterm.mappers;



import com.duymeke.endterm.dto.CategoryDto;
import com.duymeke.endterm.models.CategoryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    @Mapping(target = "nameDto", source = "name")
    CategoryDto toDto(CategoryEntity entity);
    @Mapping(target = "name", source = "nameDto")
    CategoryEntity toEntity(CategoryDto dto);

    List<CategoryDto> toDtoList(List<CategoryEntity> entities);
}

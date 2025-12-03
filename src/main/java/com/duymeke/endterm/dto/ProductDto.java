package com.duymeke.endterm.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private Long id;
    private String nameDto;
    private String descriptionDto;
    private SellerDto sellerDto;
    private List<CategoryDto> categoriesDto;

}

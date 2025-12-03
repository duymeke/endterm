package com.duymeke.endterm.services;



import com.duymeke.endterm.dto.SellerDto;

import java.util.List;

public interface SellerService {
    List<SellerDto> getAllSellers();
    SellerDto getSellerById(Long id);
    SellerDto createSeller(SellerDto sellerDto);
    SellerDto updateSeller(Long id, SellerDto sellerDto);
    boolean deleteSeller(Long id);
}

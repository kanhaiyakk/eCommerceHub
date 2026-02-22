package com.ecommercehub.service;

import com.ecommercehub.dto.AddressDTO;
import java.util.List;

public interface AddressService {
    AddressDTO createAddress(AddressDTO addressDTO);
    List<AddressDTO> getUserAddresses();
    AddressDTO updateAddress(Long id, AddressDTO addressDTO);
    void deleteAddress(Long id);
    AddressDTO getAddressById(Long id);
}

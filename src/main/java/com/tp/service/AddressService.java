package com.tp.service;

import com.tp.model.dto.AddressDto;
import com.tp.model.entities.User;


import java.util.List;

public interface AddressService {
    List<AddressDto> getAllAddresses(String email);
    public List<AddressDto> addAddresses(List<AddressDto> addressDtos, User user);

    public AddressDto addAddress(AddressDto addressDto, User user);

    public void deleteAddressById(int addressId);

    public void deleteAddressByUserIdAndAddressId(int userId, int addressId);
}

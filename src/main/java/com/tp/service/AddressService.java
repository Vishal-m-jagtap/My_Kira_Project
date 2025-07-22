package com.tp.service;

import com.tp.model.dto.AddressDto;
import jakarta.validation.Valid;
import com.tp.model.entities.User;

import java.util.List;

public interface AddressService {
    AddressDto getAddressByUserId(int userId);

    public List<AddressDto> addAddresses(List<AddressDto> addressDtos, User user);

    public AddressDto addAddress(AddressDto addressDto, User user);

    public void deleteAddressById(int addressId);

    public void deleteAddressByUserIdAndAddressId(int userId, int addressId);
    AddressDto updateAddressByUserId(int userId, @Valid AddressDto addressDto);


}

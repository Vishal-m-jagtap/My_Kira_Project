package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.AddressNotFoundException;
import com.tp.exceptions.ResourceNotFoundException;
import com.tp.model.dto.AddressDto;
import com.tp.model.entities.Address;
import com.tp.model.entities.User;
import com.tp.repository.AddressRepository;
import com.tp.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final ModelMapper modelMapper;

    @Override
    public AddressDto addAddress(AddressDto addressDto, User user) {
        // Map DTO to entity
        Address address = modelMapper.map(addressDto, Address.class);
        address.setUser(user);

        // Save entity
        Address savedAddress = addressRepository.save(address);

        // Map entity to DTO for response
        return modelMapper.map(savedAddress, AddressDto.class);
    }

    @Override
    public List<AddressDto> addAddresses(List<AddressDto> addressDtos, User user) {

        List<Address> addresses = new ArrayList<>();

        for (AddressDto dto : addressDtos) {
            Address address = modelMapper.map(dto, Address.class);
            address.setUser(user);
            addresses.add(address);
        }

        List<Address> savedAddresses = addressRepository.saveAll(addresses);

        List<AddressDto> result = new ArrayList<>();

        for (Address saved : savedAddresses) {
            AddressDto dto = modelMapper.map(saved, AddressDto.class);
            result.add(dto);
        }

        return result;
    }

    @Override
    public void deleteAddressById(int addressId) {
        if (!addressRepository.existsById(addressId)) {
            throw new AddressNotFoundException(ExceptionConstant.ADDRESS_NOT_FOUND);
        }
        addressRepository.deleteById(addressId);
    }

    @Override
    public void deleteAddressByUserIdAndAddressId(int userId, int addressId) {
        Optional<Address> optionalAddress = addressRepository.findByIdAndUserId(addressId, userId);

        if (optionalAddress.isEmpty()) {
            throw new AddressNotFoundException(ExceptionConstant.ADDRESS_NOT_FOUND);
        }

        addressRepository.deleteById(addressId);
    }

}

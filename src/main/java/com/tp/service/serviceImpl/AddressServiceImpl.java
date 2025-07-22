package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.AddressNotFoundException;
import com.tp.exceptions.UserNotFoundException;
import com.tp.model.dto.AddressDto;
import com.tp.model.entities.Address;
import com.tp.model.entities.User;
import com.tp.repository.AddressRepository;
import com.tp.repository.UserRepository;
import com.tp.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    @Override
    public AddressDto getAddressByUserId(int userId) {
        Address address=addressRepository.findAddressByUserId(userId);
        if (address==null){
        throw new AddressNotFoundException(ExceptionConstant.ADDRESS_NOT_FOUND);
        }
        return modelMapper.map(address,AddressDto.class);
    }

    @Override
    public AddressDto updateAddressByUserId(int userId, AddressDto addressDto) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isEmpty()) {
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }

        Address address = addressRepository.findByUserId(userId);
        if (address == null) {
            throw new AddressNotFoundException(ExceptionConstant.ADDRESS_NOT_FOUND);
        }

        address.setName(addressDto.getName());
        address.setMobileNumber(addressDto.getMobileNumber());
        address.setFlatNumber(addressDto.getFlatNumber());
        address.setBuilding(addressDto.getBuilding());
        address.setApartment(addressDto.getApartment());
        address.setArea(addressDto.getArea());
        address.setLandmark(addressDto.getLandmark());
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setCountry(addressDto.getCountry());
        address.setPinCode(addressDto.getPinCode());

        Address updated = addressRepository.save(address);
        return modelMapper.map(updated, AddressDto.class);
    }
}


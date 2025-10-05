package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.AddressNotFoundException;
import com.tp.exceptions.ResourceNotFoundException;
import com.tp.exceptions.UserNotFoundException;
import com.tp.model.dto.AddressDto;
import com.tp.model.entities.Address;
import com.tp.model.entities.User;
import com.tp.repository.AddressRepository;
import com.tp.repository.UserRepository;
import com.tp.service.AddressService;
import jakarta.transaction.Transactional;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

// this is my Address service Implementation
    public AddressDto getAddressByUserId(int userId) {
        Address address = addressRepository.findAddressByUserId(userId);
        if (address == null) {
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
    @Override
    public List<AddressDto> getAllAddresses(String email) {
        User user=userRepository.findUserByEmail(email);
        if (user==null){
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        List<Address>addresses=user.getAddresses();
//        List<Address>addresses=addressRepository.findAllByUserEmail(email);
        return addresses.stream().map(address -> modelMapper.map(address,AddressDto.class))
                .collect(Collectors.toList());
    }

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


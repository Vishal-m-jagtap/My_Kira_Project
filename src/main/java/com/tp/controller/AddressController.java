package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.constants.Constant;
import com.tp.constants.Constant;
import com.tp.constants.ExceptionConstant;
import com.tp.model.dto.AddressDto;
import com.tp.model.dto.ResponseDto;
import com.tp.model.entities.User;
import com.tp.model.entities.User;
import com.tp.service.AddressService;
import com.tp.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private final UserService userService;
    private final AddressService addressService;


    @GetMapping("/{userId}")
    public ResponseEntity<ResponseDto<AddressDto>> getAddressByUserId(@PathVariable int userId) {
        AddressDto addressDto = addressService.getAddressByUserId(userId);
        return ResponseEntity.ok
                (new ResponseDto<>(HttpStatus.OK.value(),
                        Constant.ADDRESS_FETCHED_SUCCESSFULLY, addressDto));
    }

    @PostMapping("/add")
    public ResponseEntity<ResponseDto<AddressDto>> addAddress(@Valid @RequestBody AddressDto addressDto) {
        User user = userService.getUserById(addressDto.getUserId());
        AddressDto savedAddressDto = addressService.addAddress(addressDto, user);

        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.CREATED.value(),
                Constant.ADDRESS_ADD_SUCCESS, savedAddressDto));
    }

    @PutMapping("/update/{userId}")
    public ResponseEntity<ResponseDto<AddressDto>> updateAddressByUserId(
            @PathVariable int userId,
            @Valid @RequestBody AddressDto addressDto) {

        AddressDto updatedAddress = addressService.updateAddressByUserId(userId, addressDto);
        return ResponseEntity.ok(
                new ResponseDto<>(HttpStatus.OK.value(),
                        Constant.ADDRESS_UPDATED_SUCCESSFULLY, updatedAddress)
        );
    }


    @PostMapping("/addMultiple")
    public ResponseEntity<ResponseDto<List<AddressDto>>> addMultipleAddresses(
            @Valid @RequestBody List<AddressDto> addressDtos) {

        if (addressDtos.isEmpty()) {
            return ResponseEntity.ok(new ResponseDto<>(HttpStatus.NOT_FOUND.value(), ExceptionConstant.ADDRESS_NOT_FOUND, null));
        }

        // Assuming all addresses belong to the same user (userId in first DTO)
        User user = userService.getUserById(addressDtos.get(0).getUserId());

        List<AddressDto> savedAddresses = addressService.addAddresses(addressDtos, user);

        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.CREATED.value(),
                Constant.ADDRESS_ADD_SUCCESS, savedAddresses));
    }

    @DeleteMapping("/delete/{addressId}")
    public ResponseEntity<ResponseDto<String>> deleteAddress(@PathVariable int addressId) {
        addressService.deleteAddressById(addressId);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.ADDRESS_DELETE_SUCCESS, null));
    }

    @DeleteMapping("/user/{userId}/delete/{addressId}")
    public ResponseEntity<ResponseDto<String>> deleteUserAddress(
            @PathVariable int userId,
            @PathVariable int addressId) {
        addressService.deleteAddressByUserIdAndAddressId(userId, addressId);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.ADDRESS_DELETE_SUCCESS, null));
    }
    @GetMapping("/getAllAddresses")
    public ResponseEntity<ResponseDto>getAllAddresses(@RequestParam String email){
        List<AddressDto>addresses=addressService.getAllAddresses(email);
        return ResponseEntity.status(HttpStatus.OK).
                body(new ResponseDto(HttpStatus.OK.value(), Constant.All_ADDRESSES_OF_USER_FETCHED_SUCCESS,addresses));
    }


}

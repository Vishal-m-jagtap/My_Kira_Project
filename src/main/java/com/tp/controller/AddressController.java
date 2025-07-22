package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.AddressDto;
import com.tp.model.dto.ResponseDto;
import com.tp.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;

    @GetMapping("/{userId}")
    public ResponseEntity<ResponseDto<AddressDto>> getAddressByUserId(@PathVariable int userId) {
        AddressDto addressDto = addressService.getAddressByUserId(userId);
        return ResponseEntity.ok
                (new ResponseDto<>(HttpStatus.OK.value(),
                        Constant.ADDRESS_FETCHED_SUCCESSFULLY,addressDto));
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
}
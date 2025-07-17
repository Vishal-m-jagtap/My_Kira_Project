package com.tp.service;

import com.tp.model.dto.UserDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    void deleteUserByMobileNum(String mobileNumber);

    void deleteUserByEmail(String email);

    void deleteUserById(int id);

    UserDto updateUserByMobileNumber(String mobileNumber,UserDto userDto);

    UserDto updateUserByEmail(String email, UserDto userDto);

    public Page<UserDto> getAllUsers(int pageNumber, int pageSize);
}

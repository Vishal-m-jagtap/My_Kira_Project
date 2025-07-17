package com.tp.service;

import com.tp.model.dto.LoginRequestDto;
import com.tp.model.dto.RegisterRequestDto;
import com.tp.model.dto.UserDto;
import com.tp.model.entities.User;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    UserDto registerUser(RegisterRequestDto requestDto);

    String login(LoginRequestDto loginRequestDto);

    void deleteUserByMobileNum(String mobileNumber);

    void deleteUserByEmail(String email);

    void deleteUserById(int id);

    UserDto updateUserByMobileNumber(String mobileNumber,UserDto userDto);

    UserDto updateUserByEmail(String email, UserDto userDto);

    public Page<UserDto> getAllUsers(int pageNumber, int pageSize);

    UserDto getUserByEmail(String email);

    User getUserById(@NotNull(message = "User ID is required") Integer userId);
}

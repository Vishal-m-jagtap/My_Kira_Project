package com.tp.service;

import com.tp.model.dto.*;
import com.tp.model.entities.User;
import jakarta.validation.constraints.NotNull;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserService {
  //  UserDto registerUser(RegisterRequestDto requestDto);
      UserDto registerUser(RegisterRequestDto registerRequestDto);

    String login(LoginRequestDto loginRequestDto);

    void deleteUserByMobileNum(String mobileNumber);

    void deleteUserByEmail(String email);

    void deleteUserById(int id);

    UserDto updateUserByMobileNumber(String mobileNumber,UserDto userDto);

    UserDto updateUserByEmail(String email, UserDto userDto);

    public Page<UserDto> getAllUsers(int pageNumber, int pageSize);

    UserDto getUserByEmail(String email);

    User getUserById(@NotNull(message = "User ID is required") Integer userId);


    public User getUserById(int id);

    public ResponseEntity<ResponseDto<UserResponseDto>> uploadProfileImageByEmail(String email, MultipartFile imageFile);

    void logout(String authorization, Authentication authentication);
}

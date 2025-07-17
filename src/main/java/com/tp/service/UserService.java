package com.tp.service;

import com.tp.model.dto.LoginRequestDto;
import com.tp.model.entities.User;

public interface UserService {
    User login(LoginRequestDto loginRequestDto);

    void deleteUserByEmail(String email);

    User findUserByEmail(String email);
}

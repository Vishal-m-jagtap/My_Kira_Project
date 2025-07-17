package com.tp.service.serviceimpl;

import com.tp.model.dto.LoginRequestDto;
import com.tp.model.entities.User;
import com.tp.repository.UserRepository;
import com.tp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User login(LoginRequestDto loginRequestDto) {
        Optional<User> user = userRepository.findByEmail(loginRequestDto.getEmail());
        if (user.isPresent() && user.get().getPassword().equals(loginRequestDto.getPassword())) {
            return user.get();
        }
        throw new RuntimeException("Invalid credentials");
    }

    @Override
    public void deleteUserByEmail(String email) {
        if (!userRepository.existsByEmail(email)) {
            throw new RuntimeException("User not found with email: " + email);
        }
        userRepository.deleteUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found with email: "+email));

        }
    }






package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.UserAlreadyExistException;
import com.tp.exceptions.BadCredentials;
import com.tp.exceptions.UserNotFoundException;
import com.tp.model.dto.LoginRequestDto;
import com.tp.model.dto.RegisterRequestDto;
import com.tp.model.dto.UserDto;
import com.tp.model.entities.Cart;
import com.tp.model.entities.User;
import com.tp.model.enums.UserRole;
import com.tp.model.enums.UserStatus;
import com.tp.repository.UserRepository;
import com.tp.service.EmailService;
import com.tp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final EmailService emailService;

    @Override
    public UserDto login(LoginRequestDto loginRequestDto) {
        User user = userRepository.findUserByEmail(loginRequestDto.getEmail());

        if (user == null) {
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        else if(!user.getPassword().equals(loginRequestDto.getPassword())){
            throw new BadCredentials(ExceptionConstant.USER_CREDENTIALS);
        }
        return modelMapper.map(user, UserDto.class);
    }


    @Override
    public void deleteUserByMobileNum(String mobileNumber) {
        User user= userRepository.findUserByMobileNumber(mobileNumber);
        if (user==null){
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        userRepository.delete(user);
    }

    @Override
    public void deleteUserByEmail(String email) {
        User user= userRepository.findUserByEmail(email);
        if (user==null){
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        userRepository.delete(user);
    }

    @Override
    public void deleteUserById(int id) {
        Optional<User> user= userRepository.findById(id);
        if (user.isEmpty()){
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        userRepository.delete(user.get());
    }

    @Override
    public UserDto updateUserByMobileNumber(String mobileNumber, UserDto userDto) {
        User existingUser = userRepository.findUserByMobileNumber(mobileNumber);
        System.out.println("user mobile:->"+mobileNumber);
        System.out.println("extUser=>:"+existingUser);
        if (existingUser == null) {
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        modelMapper.map(userDto, existingUser);
        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser, UserDto.class);
    }

    @Override
    public UserDto updateUserByEmail(String email, UserDto userDto) {
        User existingUser = userRepository.findUserByEmail(email);
        System.out.println("user Email input:->"+email);
        System.out.println(existingUser);
        if (existingUser == null) {
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        modelMapper.map(userDto, existingUser);
        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser, UserDto.class);
    }


    @Override
    public Page<UserDto> getAllUsers(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("id").ascending());
        Page<User> usersPage = userRepository.findAll(pageable);
        return usersPage.map(user -> modelMapper.map(user, UserDto.class));
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND));

        return modelMapper.map(user, UserDto.class);
    }

    public User getUserById(int id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isEmpty())
        {
            new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }

        return user.orElse(null);

    }

    public UserDto registerUser(RegisterRequestDto requestDto) {
        Optional<User> existingUser = userRepository.findByEmail(requestDto.getEmail());
        if (existingUser.isPresent()) {
            throw new UserAlreadyExistException("Email already exists");
        }

        // Map DTO to entity
        User user = modelMapper.map(requestDto, User.class);
        user.setStatus(UserStatus.INACTIVE);  // or ACTIVE as per your logic
        user.setRole(UserRole.USER);
                   // Set default role

        // Create and assign cart
        Cart cart = new Cart();
        cart.setUser(user);
        user.setCart(cart);
        user.setRole(user.getRole());
        // Save user (and cascade saves cart if mapped)
        User savedUser = userRepository.save(user);

        emailService.sendRegistrationEmail("noorainrsheikh@gmail.com",user.getEmail(), user.getName());
        System.out.println("Mail Sent Successfully.....");

        // Map back to UserDto for response
        UserDto userDto = modelMapper.map(savedUser, UserDto.class);
        return userDto;
    }



}
package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.BadCredentials;
import com.tp.exceptions.UserAlreadyExistException;
import com.tp.exceptions.UserNotFoundException;
import com.tp.model.dto.LoginRequestDto;
import com.tp.model.dto.RegisterRequestDto;
import com.tp.model.dto.UserDto;
import com.tp.model.entities.Cart;
import com.tp.model.entities.User;
import com.tp.model.enums.UserRole;
import com.tp.model.enums.UserStatus;
import com.tp.repository.UserRepository;
import com.tp.security.JwtUtil;
import com.tp.service.EmailService;
import com.tp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.tp.model.enums.UserStatus.ACTIVE;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final EmailService emailService;

    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder;

    @Override
    public String login(LoginRequestDto loginRequestDto) {
        Optional<User> user = userRepository.findByEmail(loginRequestDto.getEmail());
        if (!user.isPresent()) {            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        if (encoder.matches(loginRequestDto.getPassword(), user.get().getPassword())) {
            user.get().setStatus(ACTIVE);
            String token = jwtUtil.generateToken(loginRequestDto.getEmail(), user.get().getRole().name());
            return token;
        }
        throw new BadCredentials(ExceptionConstant.WRONG_PASSWORD);
    }



    @Override
    public UserDto registerUser(RegisterRequestDto requestDto) {
        Optional<User> existingUser = userRepository.findByEmail(requestDto.getEmail());
        if (existingUser.isPresent()) {
            throw new UserAlreadyExistException("Email already exists");
        }
        User user = modelMapper.map(requestDto, User.class);
        user.setPassword(encoder.encode(user.getPassword())); // <----- ENCODE HERE!
        user.setStatus(UserStatus.INACTIVE);
        user.setRole(UserRole.USER);
        Cart cart = new Cart();
        cart.setUser(user);
        user.setCart(cart);
        User savedUser = userRepository.save(user);
        emailService.sendRegistrationEmail("noorainrsheikh@gmail.com",user.getEmail(), user.getName());
        return modelMapper.map(savedUser, UserDto.class);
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
    @PreAuthorize("hasRole('ADMIN')")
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

    @Override
    public User getUserById(Integer userId) {
            Optional<User> user = userRepository.findById(userId);
            if(user.isEmpty())
            {
                new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
            }

            return user.orElse(null);

    }

}
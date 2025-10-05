package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.LoginRequestDto;
import com.tp.model.dto.RegisterRequestDto;
import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.UserDto;
import com.tp.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

//    @PostMapping("/register")
//    public ResponseEntity<ResponseDto<UserDto>> register(@Valid @RequestBody RegisterRequestDto requestDto) {
//        UserDto userDto = userService.registerUser(requestDto);
//        return ResponseEntity.ok(new ResponseDto<>(200, "User Register Successfully", userDto));
//    }

    @PostMapping("/register")
         public ResponseEntity<ResponseDto<UserDto>>register(@Valid  @RequestBody RegisterRequestDto requestDto){
          UserDto userDto =userService.registerUser(requestDto);
          return ResponseEntity.ok(new ResponseDto<>(200 , "User register Successfully", userDto));
         }








    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto loginRequestDto) {
        String token = userService.login(loginRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(token);
    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request, Authentication authentication) {
        userService.logout(request.getHeader("Authorization"), authentication);
        return ResponseEntity.ok("Logout successful.");
    }

    @DeleteMapping("/deleteByMobileNumber")
    public ResponseEntity<ResponseDto>deleteUserByMobileNum(@RequestParam String mobileNumber){
            userService.deleteUserByMobileNum(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.USER_DELETED_SUCCESS,null));
    }
    @DeleteMapping("/deleteByEmail")
    public ResponseEntity<ResponseDto>deleteUserByEmail(@RequestParam String email){
        userService.deleteUserByEmail(email);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.USER_DELETED_SUCCESS,null));
    }
    @DeleteMapping("/deleteById")
    public ResponseEntity<ResponseDto>deleteUserById(@RequestParam int id){
        userService.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.USER_DELETED_SUCCESS,null));
    }
    @PatchMapping("/updateUserByMobileNumber")
    public ResponseEntity<ResponseDto>updateUserByMobileNumber(@RequestParam String mobileNumber,@RequestBody UserDto userDto){

        UserDto userDto1= userService.updateUserByMobileNumber(mobileNumber,userDto);
        System.out.println("mobile number "+ mobileNumber);

       return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.USER_UPDATED_SUCCESS,userDto1));
    }
    @PatchMapping("/updateUserByEmail")
    public ResponseEntity<ResponseDto>updateUserByEmail(@RequestParam String email,@RequestBody UserDto userDto){
        UserDto userDto1= userService.updateUserByEmail(email,userDto);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.USER_UPDATED_SUCCESS,userDto1));
    }
    @GetMapping("/getAllUsers")
    public ResponseEntity<ResponseDto<Page<UserDto>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<UserDto> users = userService.getAllUsers(page, size);

        ResponseDto<Page<UserDto>> response = new ResponseDto<>(
                HttpStatus.OK.value(),
                Constant.ALL_USERS_FETCHED,
                users
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity<ResponseDto<UserDto>> getUserByEmail(@PathVariable String email) {
        UserDto userDto = userService.getUserByEmail(email);
        return ResponseEntity.ok(new ResponseDto<>(200, "User fetched successfully", userDto));
    }


}

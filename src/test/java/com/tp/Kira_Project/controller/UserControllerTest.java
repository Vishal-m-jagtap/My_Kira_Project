package com.tp.Kira_Project.controller;

import com.tp.controller.UserController;
import com.tp.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;


public class UserControllerTest {

    @Mock
    UserService userService;
    @InjectMocks
     UserController userController;

    @Test
    void getUserByMainShouldGetUserMailByMailSuccessfully(){

        userController.getUserByEmail();
    }
}

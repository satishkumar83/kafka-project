package com.example.controller;

import com.example.dto.UserDto;
import com.example.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    //@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping("/register")
    public UserDto registerUser(@Valid @RequestBody(required = true) UserDto user){
        return userService.registerUser(user);
    }

    @GetMapping("/read/{username}")
    public UserDto getUser(@PathVariable String username){
        return userService.getUser(username);
    }

    @PostMapping("/login")
    public String login(@RequestBody UserDto user){
        return userService.verifyUser(user);
    }
}

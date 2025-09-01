package com.example.service;

import com.example.dto.UserDto;
import com.example.mapping.UserMap;
import com.example.repository.UserRepository;
import com.example.security.JWTService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder,
                       AuthenticationManager authenticationManager, JWTService jwtService) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public UserDto registerUser(UserDto user) {
        user.setUserPassword(bCryptPasswordEncoder.encode(user.getUserPassword()));
        return UserMap.INSTANCE.toDTO(userRepository.save(UserMap.INSTANCE.toModel(user)));
    }

    public UserDto getUser(String username) {
        return UserMap.INSTANCE.toDTO(userRepository.findByUserName(username));
    }

    public String verifyUser(UserDto user) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUserName(), user.getUserPassword()));
        if(authentication.isAuthenticated())
            return jwtService.generateToken(user.getUserName());
        else
            throw new UsernameNotFoundException("Invalid User");
    }
}

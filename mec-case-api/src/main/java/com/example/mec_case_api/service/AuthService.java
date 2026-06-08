package com.example.mec_case_api.service;

import com.example.mec_case_api.dto.AuthResponse;
import com.example.mec_case_api.dto.LoginRequest;
import com.example.mec_case_api.dto.RegisterRequest;
import com.example.mec_case_api.exception.InvalidCredentialsException;
import com.example.mec_case_api.exception.UsernameAlreadyExistsException;
import com.example.mec_case_api.model.User;
import com.example.mec_case_api.repository.UserRepository;
import com.example.mec_case_api.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    public String register(RegisterRequest request){
        if(userRepository.findByUsername(request.getUsername()).isPresent()){
            throw new UsernameAlreadyExistsException("Username already exists");

        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        userRepository.save(user);
        return "User registered successfully";
    }


    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));
        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());
        if(!passwordMatches){
            throw new InvalidCredentialsException("Invalid username or password");
        }
        String token = jwtService.generateToken(user.getUsername());
        return new AuthResponse(token);
    }
}

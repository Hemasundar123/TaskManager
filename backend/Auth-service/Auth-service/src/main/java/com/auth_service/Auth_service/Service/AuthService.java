package com.auth_service.Auth_service.Service;

import com.auth_service.Auth_service.DTO.AuthResponse;
import com.auth_service.Auth_service.DTO.LoginRequest;
import com.auth_service.Auth_service.DTO.RegisterRequest;
import com.auth_service.Auth_service.Model.User;
import com.auth_service.Auth_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;



    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if(userRepository.existsByUsername(request.getUsername())){
            throw new RuntimeException("Username already exists");
        }
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already Exists!...");
        }


        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setFirstname(request.getFirstname());
        user.setLastname(request.getLastname());
        user.setEmail(request.getEmail());

        Set<String> roles = request.getRoles() != null ? request.getRoles() : new HashSet<>();
        if(roles.isEmpty()){
            roles.add("ROLE_USER");
        }
        user.setRoles(roles);
        userRepository.save(user);

        return new AuthResponse(user.getUsername(), user.getEmail(), user.getRoles());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid Credentials!..."));


        if(!request.getPassword().equals(user.getPassword())){
            throw new RuntimeException("Invalid Credentials");
        }

        if(!user.isEnabled()){
            throw new RuntimeException("Account is disabled");
        }

        return new AuthResponse(user.getUsername(), user.getEmail(), user.getRoles());
    }
}
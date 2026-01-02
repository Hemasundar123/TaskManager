package com.auth_service.Auth_service.Service;

import com.auth_service.Auth_service.DTO.AuthResponse;
import com.auth_service.Auth_service.DTO.LoginRequest;
import com.auth_service.Auth_service.DTO.RegisterRequest;
import com.auth_service.Auth_service.Model.User;
import com.auth_service.Auth_service.Security.JwtUtil;
import com.auth_service.Auth_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

public class AuthService {

    @Autowired
    private UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse login(LoginRequest request) {
       User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("Invalid Credentials!..."));

       if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
           throw new RuntimeException("Invalid Credentials");
       }

       if(!user.isEnabled()){
           throw new RuntimeException("Account is disabled");
       }

       String token = jwtUtil.generateToken(user.getUsername(),user.getRoles());

       return new AuthResponse(token,user.getUsername(),user.getEmail());
    }
    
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
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstname(request.getFirstname());
        user.setLastname(request.getLastname());
        user.setEmail(request.getEmail());

        Set<String> roles = request.getRoles()!=null ? request.getRoles():new HashSet<>();
        if(roles.isEmpty()){
            roles.add("ROLE_USER");
        }
        user.setRoles(roles);
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername(),user.getRoles());

        return new AuthResponse(token,user.getUsername(),user.getEmail());

    }

    public boolean validateToken(String token) {
        return jwtUtil.isTokenValid(token);
    }

}

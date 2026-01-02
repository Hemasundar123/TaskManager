package com.auth_service.Auth_service.Controller;


import com.auth_service.Auth_service.DTO.LoginRequest;
import com.auth_service.Auth_service.DTO.RegisterRequest;
import com.auth_service.Auth_service.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(authService.register(request));
    }
    @PostMapping("/login")
    public  ResponseEntity login(@RequestBody LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/validate")
    public ResponseEntity validateToken(@RequestParam String token){
        return ResponseEntity.ok(authService.validateToken(token));
    }

    @PostMapping("/token")
    public ResponseEntity generateToken(@RequestParam String token){
        return ResponseEntity.ok(authService.generateToken(token));
    }
}

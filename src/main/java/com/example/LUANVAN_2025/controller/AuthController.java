package com.example.LUANVAN_2025.controller;

import com.example.LUANVAN_2025.DAO.RegisterRequest; 
import com.example.LUANVAN_2025.DAO.LoginRequest;    
import com.example.LUANVAN_2025.model.NguoiDung;
import com.example.LUANVAN_2025.service.AuthService;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth") 
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest) {
        
        try {
            NguoiDung newUser = authService.register(registerRequest);
            return new ResponseEntity<>(newUser, HttpStatus.CREATED); 
            
        } catch (IllegalStateException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT); 
            
        } catch (Exception e) {
            return new ResponseEntity<>("Đăng ký thất bại: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        try {
            // Gọi service để xác thực và lấy JWT Token
            String token = authService.login(loginRequest);
            
            // Trả về Token trong một đối tượng Response (nên tạo DTO để trả về)
            return ResponseEntity.ok(Map.of("token", token));
            
        } catch (org.springframework.security.core.AuthenticationException e) {
            // Bắt lỗi khi email/mật khẩu không đúng
            return new ResponseEntity<>("Email hoặc mật khẩu không hợp lệ.", HttpStatus.UNAUTHORIZED);
            
        } catch (Exception e) {
            return new ResponseEntity<>("Đăng nhập thất bại: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    
}
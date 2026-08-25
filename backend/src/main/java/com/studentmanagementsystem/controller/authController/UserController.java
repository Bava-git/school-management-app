package com.studentmanagementsystem.controller.authController;

import com.studentmanagementsystem.dto.AuthResponse;
import com.studentmanagementsystem.dto.ChangePasswordRequest;
import com.studentmanagementsystem.dto.LoginRequest;
import com.studentmanagementsystem.dto.RefreshTokenRequest;
import com.studentmanagementsystem.dto.RegisterRequest;
import com.studentmanagementsystem.dto.TempPasswordRequest;
import com.studentmanagementsystem.dto.UnblockRequest;
import com.studentmanagementsystem.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    private final AuthService authService;

    public UserController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refresh(request));
    }

    @PostMapping("/changepassword")
    public ResponseEntity<String> changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(request);
        return ResponseEntity.ok("Password updated successfully");
    }

    @PostMapping("/unblock")
    public ResponseEntity<String> unBlockUser(@Valid @RequestBody UnblockRequest request) {
        authService.unblockUser(request);
        return ResponseEntity.ok("User unblock successfully");
    }

    @PostMapping("/temppassword")
    public ResponseEntity<String> tempPasswordChange(@Valid @RequestBody TempPasswordRequest request) {
        authService.tempPasswordChange(request);
        return ResponseEntity.ok("Temp password generated successfully");
    }

    @GetMapping("/validaterole")
    public ResponseEntity<Map<String, String>> roleChecker(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            return ResponseEntity.ok(Map.of("role", authService.extractRoleFromToken(token)));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("role", "ROLE_INVALID"));
    }
}
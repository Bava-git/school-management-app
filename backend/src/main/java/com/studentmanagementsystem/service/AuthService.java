package com.studentmanagementsystem.service;

import com.studentmanagementsystem.dto.AuthResponse;
import com.studentmanagementsystem.dto.ChangePasswordRequest;
import com.studentmanagementsystem.dto.LoginRequest;
import com.studentmanagementsystem.dto.RefreshTokenRequest;
import com.studentmanagementsystem.dto.RegisterRequest;
import com.studentmanagementsystem.dto.TempPasswordRequest;
import com.studentmanagementsystem.dto.UnblockRequest;

public interface AuthService {

    AuthResponse login(LoginRequest request);

    AuthResponse register(RegisterRequest request);

    AuthResponse refresh(RefreshTokenRequest request);

    void changePassword(ChangePasswordRequest request);

    void unblockUser(UnblockRequest request);

    void tempPasswordChange(TempPasswordRequest request);

    String extractRoleFromToken(String token);
}
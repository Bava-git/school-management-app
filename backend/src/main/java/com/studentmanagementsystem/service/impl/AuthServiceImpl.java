package com.studentmanagementsystem.service.impl;

import com.studentmanagementsystem.config.jwtconfig.CustomUserDetailsService;
import com.studentmanagementsystem.config.jwtconfig.JwtUtil;
import com.studentmanagementsystem.dto.AuthResponse;
import com.studentmanagementsystem.dto.ChangePasswordRequest;
import com.studentmanagementsystem.dto.LoginRequest;
import com.studentmanagementsystem.dto.RefreshTokenRequest;
import com.studentmanagementsystem.dto.RegisterRequest;
import com.studentmanagementsystem.dto.TempPasswordRequest;
import com.studentmanagementsystem.dto.UnblockRequest;
import com.studentmanagementsystem.exception.ResourceAlreadyExistException;
import com.studentmanagementsystem.model.auth.Role;
import com.studentmanagementsystem.model.auth.User;
import com.studentmanagementsystem.repository.auth.RoleRepository;
import com.studentmanagementsystem.repository.auth.UserRepository;
import com.studentmanagementsystem.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthServiceImpl implements AuthService {

    // R16: brute-force protection now lives server-side (the client-side lockout is cosmetic only).
    // NOTE: in-memory store - resets on restart and is per-instance; a distributed store
    // (Redis/bucket filter) is the production follow-up.
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    private static final long LOCK_DURATION_MS = 180_000L; // 5 minutes, mirrors the old UI constant

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final Map<String, LoginThrottleState> loginAttempts = new ConcurrentHashMap<>();

    public AuthServiceImpl(AuthenticationManager authManager,
                           JwtUtil jwtUtil,
                           CustomUserDetailsService userDetailsService,
                           UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public AuthResponse login(LoginRequest request) {
        String throttleKey = request.username() == null ? "" : request.username().toLowerCase();
        LoginThrottleState throttle =
                loginAttempts.computeIfAbsent(throttleKey, k -> new LoginThrottleState());

        synchronized (throttle) {
            if (throttle.lockedUntil > System.currentTimeMillis()) {
                long remainingSeconds = (throttle.lockedUntil - System.currentTimeMillis()) / 1000;
                throw new IllegalArgumentException(
                        "Too many failed attempts. Try again in " + remainingSeconds + " seconds.");
            }
        }

        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        } catch (BadCredentialsException ex) {
            synchronized (throttle) {
                throttle.failedAttempts++;
                if (throttle.failedAttempts >= MAX_LOGIN_ATTEMPTS) {
                    throttle.lockedUntil = System.currentTimeMillis() + LOCK_DURATION_MS;
                    throttle.failedAttempts = 0;
                }
            }
            throw ex;
        }

        synchronized (throttle) {
            throttle.failedAttempts = 0;
            throttle.lockedUntil = 0L;
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.username());
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("User not found"));
        String accessToken = jwtUtil.generateToken(userDetails, user.getUserId());
        String refreshToken = jwtUtil.generateRefreshToken(userDetails);
        return new AuthResponse(accessToken, refreshToken, 3600L);
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByUserId(request.userid()).isPresent()) {
            throw new ResourceAlreadyExistException(
                    "Credentials already generated for " + request.userid(),
                    Map.of("userid", request.userid()));
        }
        if (userRepository.findByUsername(request.username()).isPresent()) {
            throw new ResourceAlreadyExistException("Username already taken", null);
        }

        String hashedPassword = passwordEncoder.encode(request.password());

        User user = new User();
        user.setUserId(request.userid());
        user.setUsername(request.username());
        user.setPassword(hashedPassword);

        Role role = roleRepository.findByName(request.user_role())
                .orElseThrow(() -> new RuntimeException("Default role not found"));
        user.setRoles(List.of(role));

        userRepository.save(user);

        UserDetails registeredUser = userDetailsService.loadUserByUsername(request.username());
        String accessToken = jwtUtil.generateToken(registeredUser, user.getUserId());
        String refreshToken = jwtUtil.generateRefreshToken(registeredUser);
        return new AuthResponse(accessToken, refreshToken, 3600L);
    }

    @Override
    @Transactional
    public AuthResponse refresh(RefreshTokenRequest request) {
        String username = jwtUtil.extractUsernameFromRefreshToken(request.refreshToken());
        if (username == null) {
            throw new IllegalArgumentException("Invalid refresh token");
        }
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        String accessToken = jwtUtil.generateToken(userDetails, user.getUserId());
        String refreshToken = jwtUtil.generateRefreshToken(userDetails);
        return new AuthResponse(accessToken, refreshToken, 3600L);
    }

    @Override
    @Transactional
    public void changePassword(ChangePasswordRequest request) {
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(request.oldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Incorrect old password");
        }
        String hashedNewPassword = passwordEncoder.encode(request.newPassword());
        user.setPassword(hashedNewPassword);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void unblockUser(UnblockRequest request) {
        User user = userRepository.findByUserId(request.userid())
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setAccBlockstatus(Boolean.parseBoolean(request.acc_blockstatus()));
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void tempPasswordChange(TempPasswordRequest request) {
        User user = userRepository.findByUserId(request.userid())
                .orElseThrow(() -> new RuntimeException("User not found"));
        String hashedNewPassword = passwordEncoder.encode(request.tempPassword());
        user.setPassword(hashedNewPassword);
        userRepository.save(user);
    }

    @Override
    public String extractRoleFromToken(String token) {
        return jwtUtil.extractRoles(token);
    }

    private static final class LoginThrottleState {
        private int failedAttempts;
        private long lockedUntil;
    }
}

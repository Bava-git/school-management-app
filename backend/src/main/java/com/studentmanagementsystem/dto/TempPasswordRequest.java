package com.studentmanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;

public record TempPasswordRequest(
        @NotBlank(message = "userid is required") String userid,
        @NotBlank(message = "tempPassword is required") String tempPassword) {
}
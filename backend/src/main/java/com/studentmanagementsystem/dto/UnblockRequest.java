package com.studentmanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;

public record UnblockRequest(
        @NotBlank(message = "userid is required") String userid,
        @NotBlank(message = "acc_blockstatus is required") String acc_blockstatus) {
}
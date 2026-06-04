package com.bai5.dto;

import lombok.Data;

@Data
public class LogoutRequest {
    private String refreshToken;
}
package com.dsatracker.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegistrationRequestDTO {
    private String username;
    private String password;
    private String role; // "ADMIN" or "USER"
}

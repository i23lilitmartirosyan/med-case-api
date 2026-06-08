package com.example.mec_case_api.dto;

import lombok.Getter;
import lombok.Setter;

public class LoginRequest {

    @Getter
    @Setter
    private String username;
    @Getter
    @Setter
    private String password;
}

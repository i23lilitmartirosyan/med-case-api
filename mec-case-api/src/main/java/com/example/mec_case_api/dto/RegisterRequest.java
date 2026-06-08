package com.example.mec_case_api.dto;

import lombok.Getter;
import lombok.Setter;

public class RegisterRequest {

    //later I will add more fields here to be more realistic
    @Getter
    @Setter
    private String username;
    @Getter
    @Setter
    private String password;
}

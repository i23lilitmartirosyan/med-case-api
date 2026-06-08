package com.example.mec_case_api.exception;

import lombok.Getter;

import java.time.LocalDateTime;

public class ErrorResponse {

    @Getter
    protected int status;
    @Getter
    protected String message;
    @Getter
    protected LocalDateTime timestamp;

    public ErrorResponse(int status, String message, LocalDateTime timestamp){
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }


}

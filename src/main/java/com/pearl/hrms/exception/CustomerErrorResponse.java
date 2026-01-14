package com.pearl.hrms.exception;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class CustomerErrorResponse {

    private int status;
    private String error;
    private String path;
    private LocalDateTime timestamp;
}
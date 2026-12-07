package com.taskmanager.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponse {

    private HttpStatus status;
    private String message;
    private List<FieldErrorResponse> errorResponse;
    private LocalDateTime timestamp;



}

package com.taskmanager.utils;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
public  class ApiResponse<T> {


    HttpStatus status;
    String message;
    T data;




}

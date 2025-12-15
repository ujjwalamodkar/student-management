package com.example.studentmanagement.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiError {
    LocalDateTime timestamp;
    int status;
    String error;
    String message;
    String path;
    List<String> errors;
}


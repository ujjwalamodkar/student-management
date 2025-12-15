package com.example.studentmanagement.dto;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class StudentResponse {
    Long id;
    String fullName;
    String email;
    String phone;
    String branch;
    Integer yop;
    Boolean active;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}


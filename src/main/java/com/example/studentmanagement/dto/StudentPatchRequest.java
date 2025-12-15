package com.example.studentmanagement.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StudentPatchRequest {

    @Size(max = 255, message = "Full name must be at most 255 characters")
    private String fullName;

    @Email(message = "Email must be valid")
    private String email;

    @Size(max = 30, message = "Phone must be at most 30 characters")
    private String phone;

    @Size(max = 100, message = "Branch must be at most 100 characters")
    private String branch;

    private Integer yop;
}


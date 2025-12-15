package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentCreateRequest;
import com.example.studentmanagement.dto.StudentPatchRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.dto.StudentUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    StudentResponse create(StudentCreateRequest request);

    StudentResponse getById(Long id);

    Page<StudentResponse> list(String branch, Integer yop, Pageable pageable);

    StudentResponse update(Long id, StudentUpdateRequest request);

    StudentResponse partialUpdate(Long id, StudentPatchRequest request);

    void softDelete(Long id);
}


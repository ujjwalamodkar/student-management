package com.example.studentmanagement.service.impl;

import com.example.studentmanagement.dto.StudentCreateRequest;
import com.example.studentmanagement.dto.StudentPatchRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.dto.StudentUpdateRequest;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.BadRequestException;
import com.example.studentmanagement.exception.NotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.StudentService;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@SuppressWarnings({"DataFlowIssue", "NullAway"})
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    @Transactional
    public StudentResponse create(StudentCreateRequest request) {
        ensureEmailUnique(request.getEmail(), null);
        Student student = Student.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .branch(request.getBranch())
                .yop(request.getYop())
                .active(true)
                .build();
        Student saved = Optional.ofNullable(studentRepository.save(student))
                .orElseThrow(() -> new IllegalStateException("Student save returned null"));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        Student student = findActiveOrThrow(id);
        return toResponse(student);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> list(String branch, Integer yop, Pageable pageable) {
        return studentRepository.searchActive(branch, yop, pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional
    public StudentResponse update(Long id, StudentUpdateRequest request) {
        Student student = findActiveOrThrow(id);
        ensureEmailUnique(request.getEmail(), id);
        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setBranch(request.getBranch());
        student.setYop(request.getYop());
        return toResponse(studentRepository.save(student));
    }

    @Override
    @SuppressWarnings("DataFlowIssue")
    @Transactional
    public StudentResponse partialUpdate(Long id, StudentPatchRequest request) {
        Student student = findActiveOrThrow(id);

        if (request.getEmail() != null) {
            ensureEmailUnique(request.getEmail(), id);
            student.setEmail(request.getEmail());
        }
        if (request.getFullName() != null) {
            student.setFullName(request.getFullName());
        }
        if (request.getPhone() != null) {
            student.setPhone(request.getPhone());
        }
        if (request.getBranch() != null) {
            student.setBranch(request.getBranch());
        }
        if (request.getYop() != null) {
            student.setYop(request.getYop());
        }

        Student saved = Optional.ofNullable(studentRepository.save(student))
                .orElseThrow(() -> new IllegalStateException("Student save returned null"));
        return toResponse(saved);
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        Student student = findActiveOrThrow(id);
        student.setActive(false);
        studentRepository.save(student);
    }

    private Student findActiveOrThrow(Long id) {
        if (id == null) {
            throw new BadRequestException("Student id must not be null");
        }
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found with id: " + id));
        if (Boolean.FALSE.equals(student.getActive())) {
            throw new NotFoundException("Student not found with id: " + id);
        }
        return student;
    }

    private void ensureEmailUnique(String email, Long currentId) {
        if (email == null) {
            return;
        }
        studentRepository.findByEmailIgnoreCase(email)
                .filter(existing -> currentId == null || !existing.getId().equals(currentId))
                .ifPresent(existing -> {
                    throw new BadRequestException("Email already in use: " + email);
                });
    }

    private StudentResponse toResponse(Student student) {
        return StudentResponse.builder()
                .id(student.getId())
                .fullName(student.getFullName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .branch(student.getBranch())
                .yop(student.getYop())
                .active(student.getActive())
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();
    }
}


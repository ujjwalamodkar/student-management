package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmailIgnoreCase(String email);

    @Query("""
            SELECT s
            FROM Student s
            WHERE s.active = true
              AND (:branch IS NULL OR LOWER(s.branch) = LOWER(:branch))
              AND (:yop IS NULL OR s.yop = :yop)
            """)
    Page<Student> searchActive(@Param("branch") String branch, @Param("yop") Integer yop, Pageable pageable);
}


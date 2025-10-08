package com.example.SPRING_JWT_DEMO.repository;

import com.example.SPRING_JWT_DEMO.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
Optional<Student> findByName(String name);
}

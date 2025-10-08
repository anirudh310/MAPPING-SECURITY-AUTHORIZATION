package com.example.SPRING_JWT_DEMO.repository;

import com.example.SPRING_JWT_DEMO.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);

}

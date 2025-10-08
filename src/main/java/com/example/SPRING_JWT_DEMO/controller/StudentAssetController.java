package com.example.SPRING_JWT_DEMO.controller;

import com.example.SPRING_JWT_DEMO.Entity.Asset;
import com.example.SPRING_JWT_DEMO.Entity.Role;
import com.example.SPRING_JWT_DEMO.Entity.Student;
import com.example.SPRING_JWT_DEMO.Service.CustomUserDetailsService;
import com.example.SPRING_JWT_DEMO.Service.StudentAssetService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import static org.springframework.security.authorization.AuthorityAuthorizationManager.hasAnyRole;

@RestController
@RequestMapping("/api")
public class StudentAssetController {
    private final StudentAssetService service;
    private CustomUserDetailsService customUserDetailsService;

    public StudentAssetController(StudentAssetService service,CustomUserDetailsService customUserDetailsService) {
        this.service = service;
        this.customUserDetailsService= customUserDetailsService;
    }

    // 🧑‍🎓 USER or ADMIN
    @GetMapping("/user/students")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

//    @GetMapping("/asset/id")
//    public StudentDto getStudentByAssetId(@PathVariable Long id)
//    {
//
//    }



    // 🧑‍🎓 ADMIN only
    @PostMapping("/admin/students")
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return service.createStudent(student);
    }

    // 🧑‍🎓 ADMIN
    @PostMapping("/admin/students/{id}/assets")
    public Asset assignAsset(@PathVariable Long id, @RequestBody Asset asset) {
        return service.assignAssetToStudent(id, asset);
    }
    @GetMapping("/asset/count")
    public Map<String,Integer> AssetCount()
    {

        return service.countAssetByType();

    }
    @GetMapping("/User/Role")
    public Map<String, HashSet<Role>> getUserAndRole()
    {

        return customUserDetailsService. getUserAndRole();
    }
}

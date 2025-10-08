package com.example.SPRING_JWT_DEMO.controller;

import com.example.SPRING_JWT_DEMO.exception.InvalidCredentialsException;
import com.example.SPRING_JWT_DEMO.exception.UserAlreadyExistsException;
import com.example.SPRING_JWT_DEMO.exception.UserNotFoundException;
import com.example.SPRING_JWT_DEMO.model.AppUser;
import com.example.SPRING_JWT_DEMO.Entity.Role;
import com.example.SPRING_JWT_DEMO.repository.RoleRepository;
import com.example.SPRING_JWT_DEMO.repository.UserRepository;
import com.example.SPRING_JWT_DEMO.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(JwtUtil jwtUtil,
                          UserRepository userRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ Register new user with roles (ADMIN / USER)
    @PostMapping("/register")
    public String register(@RequestBody Map<String, Object> userMap) {
        String username = (String) userMap.get("username");
        String password = (String) userMap.get("password");
        List<String> roleNames = (List<String>) userMap.getOrDefault("roles", List.of("USER"));

        if (userRepository.findByUsername(username).isPresent()) {
            throw new UserAlreadyExistsException("User already exists with username: " + username);
        }

        AppUser newUser = new AppUser();
        newUser.setUsername(username);
        newUser.setPassword(passwordEncoder.encode(password));

        Set<Role> roles = new HashSet<>();
        for (String roleName : roleNames) {
            Role role = roleRepository.findByName(roleName)
                    .orElseGet(() -> {
                        Role newRole = new Role();
                        newRole.setName(roleName);
                        return roleRepository.save(newRole);
                    });
            roles.add(role);
        }

        newUser.setRoles(roles);
        userRepository.save(newUser);

        return "✅ User registered successfully with roles: " + roleNames;
    }

    // ✅ Login endpoint - Generate JWT token
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> user) {
        String username = user.get("username");
        String password = user.get("password");

        AppUser dbUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + username));

        if (passwordEncoder.matches(password, dbUser.getPassword())) {
            // ✅ Include roles in token
            String token = jwtUtil.generateToken(dbUser);
            return Map.of("token", token);
        } else {
            throw new InvalidCredentialsException("Invalid credentials for username: " + username);
        }
    }
}

// CustomUserDetailsService.java
package com.example.SPRING_JWT_DEMO.Service;

import com.example.SPRING_JWT_DEMO.Entity.Role;
import com.example.SPRING_JWT_DEMO.model.AppUser;
import com.example.SPRING_JWT_DEMO.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // Convert roles -> GrantedAuthorities
        Set<GrantedAuthority> authorities = appUser.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName())) // Spring expects ROLE_ prefix
                .collect(Collectors.toSet());

        return new User(appUser.getUsername(), appUser.getPassword(), authorities);
    }
    public Map<String, HashSet<Role>> getUserAndRole()
    {
        Set<String> role = new HashSet<>();
        Map<String,HashSet<Role>> UserwithRoles = new HashMap<>();

        List<AppUser> user  = userRepository.findAll();
        for(AppUser appUser:user)
        {
            UserwithRoles.put(appUser.getUsername(), (HashSet<Role>) appUser.getRoles());
        }
          return UserwithRoles;

    }
}

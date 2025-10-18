package com.example.auth_service.Service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth_service.Model.Role;
import com.example.auth_service.Model.User;
import com.example.auth_service.Repository.RoleRepository;
import com.example.auth_service.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerUser(String email, String password){
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email da ton tai");
        }
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password phai nhiu hon 6 ki tu");
        }

        Role role = roleRepository.findByName("USER")
        .orElseThrow(()-> new RuntimeException("ROLE_USER not found...."));

        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.getRoles().add(role);
        userRepository.save(user);
    }

    public void registerTeacher(String email, String password){
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email da ton tai");
        }
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password phai nhiu hon 6 ki tu");
        }

        Role role = roleRepository.findByName("TEACHER")
        .orElseThrow(()-> new RuntimeException("ROLE_TEACHER not found...."));

        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.getRoles().add(role);
        userRepository.save(user);
    }
}

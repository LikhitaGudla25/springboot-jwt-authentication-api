package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.AuthRequest;
import com.project.dto.AuthResponse;
import com.project.entity.ApplicationUser;
import com.project.jwt.JwtUtil;
import com.project.repository.ApplicationUserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private ApplicationUserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        String token =
                jwtUtil.generateToken(request.getUsername());

        return new AuthResponse(token);
    }
    
    @PostMapping("/register")
    public String register(@RequestBody ApplicationUser user) {

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        repo.save(user);

        return "User Registered Successfully";
    }
}

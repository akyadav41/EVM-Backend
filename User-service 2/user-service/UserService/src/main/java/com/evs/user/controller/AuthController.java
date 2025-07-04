package com.evs.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.evs.user.dto.AuthRequest;
import com.evs.user.dto.AuthResponse;
import com.evs.user.dto.UserDto;
import com.evs.user.entity.User;
import com.evs.user.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/evs/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
  
	@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/test")
    public ResponseEntity<String> test(){
    	return new ResponseEntity<String>(" User Service is runing successfully", HttpStatus.OK);
    }
    
    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody UserDto user) {
        System.err.println(user);
      User users=  authService.createUser(user);
        return new ResponseEntity<User>(users, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest authRequest) {
        AuthResponse response = authService.login(authRequest);
        return ResponseEntity.ok(response);
    }

	@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/validate")
    public ResponseEntity<String> validateToken(@RequestParam String token) {
        //authService.validateToken(token);
        return ResponseEntity.ok("Token is valid");
    }
}

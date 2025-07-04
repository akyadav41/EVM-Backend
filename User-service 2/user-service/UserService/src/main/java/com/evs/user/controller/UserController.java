package com.evs.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evs.user.entity.User;
import com.evs.user.enums.VoterStatus;
import com.evs.user.service.UserService;


@EnableMethodSecurity
@RestController
@RequestMapping("/api/evs/user")
public class UserController {

	@Autowired
	private UserService userService;

	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/{userId}")
	public  User getUserById(@PathVariable Long userId) {
		return userService.getUserById(userId);
	}

	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/byEmail/{emailId}")
	public User getUserByEmailId(@PathVariable String emailId) {
		return userService.getUserByEmail(emailId);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<User>getAllUsers() {
		return userService.getAllUsers();

	}

	@PreAuthorize("hasAnyRole('ADMIN','ELECTORAL_OFFICER')")
	@PutMapping("/{userId}/{status}")
	public ResponseEntity<?> changeRoleBasedUponTheVoterStatus(@PathVariable Long userId, @PathVariable VoterStatus status ) {
		return ResponseEntity.ok(userService.changeRoleBasedUponTheVoterStatus(userId,status));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{userId}")
	public String deleteUser(@PathVariable Long userId) {
		return userService.deleteUser(userId);
	}
	
}

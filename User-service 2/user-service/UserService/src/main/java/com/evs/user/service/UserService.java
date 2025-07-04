package com.evs.user.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import com.evs.user.dto.UserDto;
import com.evs.user.entity.User;
import com.evs.user.enums.VoterStatus;

public interface UserService {
   
	List<User> getAllUsers();
	String	deleteUser(Long userId);
	User getUserById(Long userId);
	User getUserByEmail(String email);
	UserDto changeRoleBasedUponTheVoterStatus(Long userId, VoterStatus status);
}


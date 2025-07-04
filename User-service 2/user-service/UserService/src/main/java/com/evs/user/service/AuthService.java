package com.evs.user.service;

import com.evs.user.dto.AuthRequest;
import com.evs.user.dto.AuthResponse;
import com.evs.user.dto.UserDto;
import com.evs.user.entity.User;

import jakarta.validation.Valid;

public interface AuthService {

	User createUser(UserDto userDto);

	AuthResponse login(@Valid AuthRequest authRequest);
	
}

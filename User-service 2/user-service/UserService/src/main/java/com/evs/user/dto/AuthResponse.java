package com.evs.user.dto;


import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.evs.user.enums.Role;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
@Scope("prototype")
public class AuthResponse {

	private String token;
	
    private Role role;
}
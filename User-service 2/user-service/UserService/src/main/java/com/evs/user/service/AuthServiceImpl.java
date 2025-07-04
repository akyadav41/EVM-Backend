package com.evs.user.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.evs.user.dto.AuthRequest;
import com.evs.user.dto.AuthResponse;
import com.evs.user.dto.UserDto;
import com.evs.user.entity.User;
import com.evs.user.enums.Role;
import com.evs.user.exception.UserAlreadyExistException;
import com.evs.user.repository.UserRepository;
import com.evs.user.security.CustomUserDetails;
import com.evs.user.security.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	AuthResponse authResponse;

	@Autowired
    private UserRepository userRepository;
	
	@Autowired
    private AuthenticationManager mgr;
	
    @Autowired
    private PasswordEncoder passwordEncoder;
	
	@Autowired
    private ModelMapper mapper;

	@Override
	public User createUser(UserDto userDto) 
	{
		User user = mapper.map(userDto, User.class);
		System.err.println(user);
		if(userRepository.findByEmail(user.getEmail())!=null)
		{
			throw new UserAlreadyExistException("User already Exist! with this email Id");
		}
		
		if(userDto.getEmail().equalsIgnoreCase("raj@gmail.com")) {
			user.setRole(Role.ADMIN);
		}
		else if(userDto.getEmail().equalsIgnoreCase("sai@gmail.com")){
			user.setRole(Role.ELECTORAL_OFFICER);
		}
		else{
			user.setRole(Role.USER);

		}
		
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		
    	 return   userRepository.save(user);		
	}

	@Override
	public AuthResponse login(AuthRequest authRequest) {

		String email = authRequest.getEmail();
		String password = authRequest.getPassword();
		System.err.println("got email and password : "+email+" "+password);
		
		Authentication  auth = mgr.authenticate(new UsernamePasswordAuthenticationToken(email,password));
		
		CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
		System.err.println("Authentication sucess!");
		System.err.println("Printing pincipal : "+customUserDetails.getEmail());
		
		String jwtToken = jwtUtil.generateJwtToken(email, customUserDetails);
		
		AuthResponse authResp=new AuthResponse();
		authResp.setToken(jwtToken);
		authResp.setRole(customUserDetails.getRole());
		
		return authResp ;
	}

	
	
}

package com.evs.user.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.evs.user.dto.UserDto;
import com.evs.user.entity.User;
import com.evs.user.enums.Role;
import com.evs.user.enums.VoterStatus;
import com.evs.user.exception.UserNotFoundException;
import com.evs.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
    private UserRepository userRepository;
	
	@Autowired
	ModelMapper mapper;
	
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
	public List<User> getAllUsers() {

		List<User>users=userRepository.findAll();
		
		if(users.size()==0)
			throw new UserNotFoundException("No users found");
		
		return users;
    	
	}

	@Override
	public String deleteUser(Long userId) {
		Optional<User> op = userRepository.findById(userId);
		if (op.isEmpty()) 
			throw new UserNotFoundException("User ID not present");
			
			userRepository.delete(op.get());
			return "User deleted successfully";
		
	}

	@Override
	public User getUserById(Long userId) {
		Optional<User> op = userRepository.findById(userId);
		if (op.isEmpty()) {
			throw new UserNotFoundException("User ID not present");
		}
		
		
		return op.get();
	}

	@Override
	public User getUserByEmail(String emailId) {
		User user = userRepository.findByEmail(emailId);
//		User user2 = user.get();		
				if (user == null) {
			throw new UserNotFoundException("User Not Found By Email"+emailId);
		}
		return user;
	}

	@Override
	public UserDto changeRoleBasedUponTheVoterStatus(Long userId, VoterStatus status) {
		
		User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("user Not found for the user id : "+userId));
		
		switch(status)
		{
		case APPROVED: user.setRole(Role.VOTER); break;
		case REJECTED: user.setRole(Role.USER); break;
		case PENDING:  user.setRole(Role.USER); break;
		}
		
		return mapper.map(userRepository.save(user), UserDto.class);

	}



}

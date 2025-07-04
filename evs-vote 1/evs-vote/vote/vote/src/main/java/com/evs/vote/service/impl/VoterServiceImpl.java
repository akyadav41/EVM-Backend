package com.evs.vote.service.impl;

import java.security.SecureRandom;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.evs.vote.client.UserClient;
import com.evs.vote.dto.VoterRequestDTO;
import com.evs.vote.entity.VoterRequestEntity;
import com.evs.vote.enums.VoterStatus;
import com.evs.vote.exception.InvalidVoterException;
import com.evs.vote.repository.VoterRepository;
import com.evs.vote.service.VoterService;

@Service
public class VoterServiceImpl implements VoterService {
	
	@Autowired
	VoterRepository voterRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	UserClient userClient;
	
	
	private static final SecureRandom random = new SecureRandom();
	
	@Override
	public VoterRequestEntity submitVoterRequest(VoterRequestDTO dto) {
	    Optional<VoterRequestEntity> existingRequest = voterRepository.findByAadhaarNumber(dto.getAadhaarNumber());

	    if (existingRequest.isPresent()) {
	        throw new InvalidVoterException("A voter with this Aadhar number already exists.");
	    }

	    VoterRequestEntity voterRequestEntity = modelMapper.map(dto, VoterRequestEntity.class);
	    voterRequestEntity.setStatus(VoterStatus.PENDING); // Optional: set default status
		voterRequestEntity.setVoterId(generateUniqueVoterId());

	    return voterRepository.save(voterRequestEntity);
	}

	
	@Override
	public VoterRequestEntity approveRequest(Long userId, VoterStatus status) {
		
	    Optional<VoterRequestEntity> voterRequestOptional = voterRepository.findByUserId(userId);

	    if (voterRequestOptional.isPresent()) {
	        VoterRequestEntity voterRequest = voterRequestOptional.get();
	        voterRequest.setStatus(status);
	        
	        ResponseEntity<?> response = userClient.changeRoleBasedUponTheVoterStatus(voterRequest.getUserId(), status);
	        
	        if(response.getStatusCode()==HttpStatus.OK)
	        {
	        	System.err.println(response.getBody());
	        	return voterRepository.save(voterRequest);
	        }
	        else {
	        	throw new RuntimeException("Error occured while changing voter request status");
	        }
	    } else {
	        throw new InvalidVoterException("Voter request with ID " + userId + " not found.");
	    }
	}
	
	private String generateUniqueVoterId() {
		String voterId;
		do {
		int number = 100000 + random.nextInt(900000); // ensures a 6-digit number
		voterId = String.valueOf(number);
		} while (voterRepository.existsByVoterId(voterId)); // ensure uniqueness
		return voterId;
		}


	@Override
	public Boolean getStatus(Long requestId) {
		// TODO Auto-generated method stub
		Optional<VoterRequestEntity> voter =  voterRepository.findById(requestId);
		if(voter.get().getStatus() == VoterStatus.APPROVED) {
			return true;
		}
		return false;
	}

///////////////////////////////////////////////////////
	@Override
	public List<VoterRequestEntity> getVoterid(Long userId) {
		return voterRepository.findVoterRequestEntityByuser_id(userId);
		
	}
	


	@Override
	public List<VoterRequestEntity> getallRequests() {
		// TODO Auto-generated method stub
		return voterRepository.findAll();
	}
	
////////////////////////////
}

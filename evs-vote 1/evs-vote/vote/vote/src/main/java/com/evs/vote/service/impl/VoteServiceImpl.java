package com.evs.vote.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.evs.vote.client.ElectionClient;
import com.evs.vote.dto.CandidateVoteCountDTO;
import com.evs.vote.dto.ElectionDto;
import com.evs.vote.dto.VoteRequestDTO;
import com.evs.vote.entity.VoteEntity;
import com.evs.vote.enums.VoterStatus;
import com.evs.vote.repository.VoteRepository;
import com.evs.vote.repository.VoterRepository;
import com.evs.vote.service.VoteService;

@Service
public class VoteServiceImpl implements VoteService {
	
	@Autowired
	VoteRepository voteRepository;
	
	@Autowired
	VoterRepository voterRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	ElectionClient electionClient;

	@Override
	public VoteEntity castVote(VoteRequestDTO dto) {

		System.out.println("enter the cast vote function");
		Long candidateId = dto.getCandidateId();
		Long electionId = dto.getElectionId();
		String voterId = dto.getVoterId();
		
		if(voteRepository.existsByCandidateId(candidateId))
		{
			throw new RuntimeException("You already casted vote.");
		}
		ResponseEntity<ElectionDto> response = electionClient.getElectionById(electionId);
		
		if(response.getStatusCode()!=HttpStatus.OK)
		{
			throw new RuntimeException("error occured while casting vote");
		}
		ElectionDto electionDto = response.getBody();
		
		System.err.println(electionDto);
		
		if(electionDto.getCandidateIds().contains(candidateId) && voterRepository.existsByVoterIdAndStatus(voterId,VoterStatus.APPROVED))
		{
			
			VoteEntity vote =new VoteEntity();
			vote.setCandidateId(candidateId);
			vote.setElectionId(electionId);
			vote.setVoterId(voterId);
			
			return voteRepository.save(vote);
		}
		else {
			throw new RuntimeException("error occured while casting vote");
		}
	
	}

	@Override
	public List<VoteEntity> getVotesByVoterId(String voterId) {
	    return voteRepository.findByVoterId(voterId);
	}

	@Override
	public List<VoteEntity> getVotesByElection(Long electionId) {
	    return voteRepository.findByElectionId(electionId);
	}

	@Override
	public List<CandidateVoteCountDTO> getCandidateVoteCountsByElectionId(Long electionId) {
		// TODO Auto-generated method stub
        return voteRepository.findCandidateVoteCountsByElectionId(electionId);

	}

	


}

package com.evs.election.serviceimpl;

import com.evs.election.apiresponse.ElectionResponseDto;
import com.evs.election.dtos.ElectionDto;
import com.evs.election.dtos.ElectionRequestDto;
import com.evs.election.entity.Election;
import com.evs.election.repository.ElectionRepository;
import com.evs.election.service.ElectionService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ElectionServiceImpl implements ElectionService {

    @Autowired
    private ElectionRepository electionRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public Election createElection(ElectionRequestDto electionRequestDto) {
    	
        Election election = mapper.map(electionRequestDto, Election.class);
        
        return electionRepository.save(election);
    }

    @Override
    public List<Election> getAllElections() {
        return electionRepository.findAll();
    }

    @Transactional
    @Override
    public ElectionDto getElectionById(Long id) 
    {
    	
    	 Election election = electionRepository.findById(id)
         .orElseThrow(() -> new EntityNotFoundException("Election not found with ID: " + id));
    	 
    	 ElectionDto electionDto = mapper.map(election, ElectionDto.class);
    	 
    	 election.getCandidates().forEach(e->electionDto.getCandidateIds().add(e.getId()));
    	 
        return electionDto;
    }

    @Override
    public List<Election> getElectionsByState(String state) {
        return electionRepository.findByStateIgnoreCase(state);
    }

	@Override
	public void deleteElectionById(Long id) {
		// TODO Auto-generated method stub
		Election election = electionRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Election not found with id " + id));
	    electionRepository.delete(election);
	}
}

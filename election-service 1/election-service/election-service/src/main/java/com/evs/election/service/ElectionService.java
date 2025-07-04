package com.evs.election.service;

import java.util.List;

import com.evs.election.dtos.ElectionDto;
import com.evs.election.dtos.ElectionRequestDto;
import com.evs.election.entity.Election;

public interface ElectionService {

	Election createElection(ElectionRequestDto electionRequestDto);

	List<Election> getAllElections();

	ElectionDto getElectionById(Long id);

	List<Election> getElectionsByState(String state);

	void deleteElectionById(Long id);

	

}

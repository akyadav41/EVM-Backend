package com.evs.election.serviceimpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evs.election.dtos.PartyRequestDto;
import com.evs.election.entity.Candidate;
import com.evs.election.entity.Election;
import com.evs.election.entity.Party;
import com.evs.election.repository.CandidateRepository;
import com.evs.election.repository.ElectionRepository;
import com.evs.election.repository.PartyRepository;
import com.evs.election.service.PartyService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PartyServiceImpl implements PartyService {

    @Autowired
    private PartyRepository partyRepository;

    @Autowired
    private ElectionRepository electionRepository;
    
    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public Party createParty(PartyRequestDto partyRequestDto) {
        Party party = mapper.map(partyRequestDto, Party.class);
        return partyRepository.save(party);
    }

    @Override
    public List<Party> getAllParties() {
        return partyRepository.findAll();
    }

    @Override
    public Party getPartyById(Long id) {
        return partyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Party not found with ID: " + id));
    }

    @Override
    public List<Party> getPartiesByElectionId(Long electionId) {
        Election election = electionRepository.findById(electionId)
                .orElseThrow(() -> new EntityNotFoundException("Election not found with ID: " + electionId));

        List<Candidate> candidates = candidateRepository.findByElection(election);

        return candidates.stream()
                .map(Candidate::getParty)
                .distinct()
                .toList();
    }

	@Override
	public void deletePartyById(Long id) {
		
		Party party = partyRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Party not found with id " + id));
	    partyRepository.delete(party);
	}

}

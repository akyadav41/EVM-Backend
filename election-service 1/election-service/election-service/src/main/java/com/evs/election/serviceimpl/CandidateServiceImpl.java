package com.evs.election.serviceimpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evs.election.dtos.CandidateReqDto;
import com.evs.election.entity.Candidate;
import com.evs.election.entity.Election;
import com.evs.election.entity.Party;
import com.evs.election.repository.CandidateRepository;
import com.evs.election.repository.ElectionRepository;
import com.evs.election.repository.PartyRepository;
import com.evs.election.service.CandidateService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CandidateServiceImpl implements CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private PartyRepository partyRepository;

    @Autowired
    private ElectionRepository electionRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public CandidateReqDto createCandidate(CandidateReqDto candidateDto) {
    	String name = candidateDto.getPartyName();
    	String electionName = candidateDto.getElectionName();

    	Party party=partyRepository.findByName(name).get();
    	
    	if(party!=null)
    	{
    		Election election = electionRepository.findByName(electionName);
    		if(election!=null)
    		{
    			Candidate candidate = mapper.map(candidateDto, Candidate.class);
    			System.out.println("INSIDE CANDIDATE");
    			candidate.setParty(party);
    			System.out.println("SETPARTY");
    			candidate.setElection(election);
    			System.out.println("SET ELECTION");
    			election.getCandidates().add(candidate);
    			System.out.println("ADD CANDIDATE IN ELECTION");
    			party.getCandidates().add(candidate);
    			System.out.println("ADD CANDIDATE IN PARTY");
    			
    			return mapper.map(candidateRepository.save(candidate), CandidateReqDto.class);
    			
    		}
    		else {
    			throw new RuntimeException("Election not found for name : "+electionName);
    		}
    	}
    	else {
			throw new RuntimeException("Party not found for name : "+name);
		}
    	
    	
    	
//        return candidateRepository.save(candidate);
    }

    @Override
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    @Override
    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Candidate not found with ID: " + id));
    }

    @Override
    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
        Candidate existing = getCandidateById(id);
        mapper.map(updatedCandidate, existing);
        return candidateRepository.save(existing);
    }

    @Override
    public void deleteCandidate(Long id) {
        Candidate candidate = getCandidateById(id);
        candidateRepository.delete(candidate);
    }

    @Override
    public Candidate getCandidateByPartyAndElection(Long partyId, Long electionId) {
        Party party = partyRepository.findById(partyId)
                .orElseThrow(() -> new EntityNotFoundException("Party not found with ID: " + partyId));

        Election election = electionRepository.findById(electionId)
                .orElseThrow(() -> new EntityNotFoundException("Election not found with ID: " + electionId));

        return candidateRepository.findByPartyAndElection(party, election)
                .orElseThrow(() -> new EntityNotFoundException("Candidate not found for given party and election"));
    }
    
    public Party getBYname(String name)
    {
    	return partyRepository.findByName(name).get();
    }
}


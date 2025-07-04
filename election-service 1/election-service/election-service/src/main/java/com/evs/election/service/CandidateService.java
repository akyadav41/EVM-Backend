package com.evs.election.service;

import java.util.List;

import com.evs.election.dtos.CandidateReqDto;
import com.evs.election.entity.Candidate;
import com.evs.election.entity.Party;

public interface CandidateService {

	CandidateReqDto createCandidate(CandidateReqDto candidate);

	List<Candidate> getAllCandidates();

	Candidate getCandidateById(Long id);

	Candidate updateCandidate(Long id, Candidate candidate);

	void deleteCandidate(Long id);

	Candidate getCandidateByPartyAndElection(Long partyId, Long electionId);

	Party getBYname(String name);
}

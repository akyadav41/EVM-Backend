package com.evs.vote.service;

import java.util.List;

import com.evs.vote.dto.CandidateVoteCountDTO;
import com.evs.vote.dto.VoteRequestDTO;
import com.evs.vote.dto.VoterRequestDTO;
import com.evs.vote.entity.VoteEntity;
import com.evs.vote.entity.VoterRequestEntity;

public interface VoteService {
 
    VoteEntity castVote(VoteRequestDTO dto);
    List<VoteEntity> getVotesByVoterId(String voterId);
    List<VoteEntity> getVotesByElection(Long electionId);
    
    List<CandidateVoteCountDTO> getCandidateVoteCountsByElectionId(Long electionId);

}

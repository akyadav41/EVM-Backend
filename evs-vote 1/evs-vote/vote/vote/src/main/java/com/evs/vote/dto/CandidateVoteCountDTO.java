package com.evs.vote.dto;

import lombok.Data;

@Data
public class CandidateVoteCountDTO {
    private Long candidateId;
    private Long voteCount;

    public CandidateVoteCountDTO(Long candidateId, Long voteCount) {
        this.candidateId = candidateId;
        this.voteCount = voteCount;
    }

    
}
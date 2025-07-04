package com.evs.vote.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.evs.vote.dto.CandidateVoteCountDTO;
import com.evs.vote.dto.VoteRequestDTO;
import com.evs.vote.entity.VoteEntity;
import com.evs.vote.service.VoteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/evs/vote")
@Tag(name = "Vote Management", description = "APIs for casting and retrieving votes")
public class VoteController {

    @Autowired 
    private VoteService voteService;

    // Cast a vote
    @PreAuthorize("hasRole('VOTER')")
    @PostMapping("/cast")
    @Operation(summary = "Cast a Vote", description = "Allows a voter to cast their vote for a candidate in an election")
    public ResponseEntity<VoteEntity> castVote(@Valid @RequestBody VoteRequestDTO dto) {
        
    	VoteEntity response = voteService.castVote(dto);
        
        return ResponseEntity.ok(response);
    }

    // Get all votes by a specific voter
    @PreAuthorize("hasAnyRole('VOTER')")
    @GetMapping("/my-votes/{voterId}")
    @Operation(summary = "Get Votes by Voter", description = "Retrieves all votes cast by a specific voter")
    public ResponseEntity<List<VoteEntity>> myVotes(@PathVariable String voterId) {
        List<VoteEntity> votes = voteService.getVotesByVoterId(voterId);
        return ResponseEntity.ok(votes);
    }

    // Get all votes for a specific election
    @GetMapping("/results/{electionId}")
    @Operation(summary = "Get Election Results", description = "Fetches all votes cast in a specific election")
    public ResponseEntity<List<VoteEntity>> resultsByElection(@PathVariable Long electionId) {
        List<VoteEntity> votes = voteService.getVotesByElection(electionId);
        return ResponseEntity.ok(votes);
    }
    
    /////////////////////////////
    
    @PreAuthorize("hasAnyRole('VOTER','USER','ADMIN','ELECTORAL_OFFICER')")
    @GetMapping("/election/{electionId}/results")
    public ResponseEntity<List<CandidateVoteCountDTO>> getVotesByElection(@PathVariable Long electionId) {
        List<CandidateVoteCountDTO> results = voteService.getCandidateVoteCountsByElectionId(electionId);
        return ResponseEntity.ok(results);
    }
    
    
    ////////////////////////////
}


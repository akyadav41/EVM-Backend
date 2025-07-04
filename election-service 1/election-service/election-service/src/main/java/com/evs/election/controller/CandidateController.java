package com.evs.election.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.evs.election.dtos.CandidateReqDto;
import com.evs.election.entity.Candidate;
import com.evs.election.entity.Party;
import com.evs.election.service.CandidateService;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    // Create a new candidate
//    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping("/addcandidate")
    public ResponseEntity<CandidateReqDto> createCandidate(@RequestBody CandidateReqDto candidate) {
    	CandidateReqDto savedCandidate = candidateService.createCandidate(candidate);
        return ResponseEntity.ok(savedCandidate);
    }

    // Get all candidates
    @PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        return ResponseEntity.ok(candidateService.getAllCandidates());
    }

    // Get candidate by ID
    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        return ResponseEntity.ok(candidateService.getCandidateById(id));
    }

    // Update candidate
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id, @RequestBody Candidate candidate) {
        return ResponseEntity.ok(candidateService.updateCandidate(id, candidate));
    }

    // Delete candidate
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }

    // Get candidate by party and election
    @PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/by-party-election")
    public ResponseEntity<Candidate> getCandidateByPartyAndElection(
            @RequestParam Long partyId,
            @RequestParam Long electionId) {
        return ResponseEntity.ok(candidateService.getCandidateByPartyAndElection(partyId, electionId));
    }
    
    @PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/getparty/{name}")
    public Party getBYname(@PathVariable String name) {
    	return candidateService.getBYname( name);
    }
}


package com.evs.election.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.evs.election.dtos.ElectionDto;
import com.evs.election.dtos.ElectionRequestDto;
import com.evs.election.entity.Election;
import com.evs.election.service.ElectionService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/evs/election")
@Slf4j
public class ElectionController {

    @Autowired
    private ElectionService electionService;

    // Create a new election
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Election> createElection(@Valid @RequestBody ElectionRequestDto electionRequestDto) {
        Election createdElection = electionService.createElection(electionRequestDto);
        return ResponseEntity.ok(createdElection);
    }

    // Get all elections
    //@PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/getall")
    public ResponseEntity<List<Election>> getAllElections() {
        return ResponseEntity.ok(electionService.getAllElections());
    }

    // Get election by ID
    @PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/{id}")
    public ResponseEntity<ElectionDto> getElectionById(@PathVariable Long id) {
        return ResponseEntity.ok(electionService.getElectionById(id));
    }

    // Get elections by state
    @PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/by-state")
    public ResponseEntity<List<Election>> getElectionsByState(@RequestParam String state) {
        return ResponseEntity.ok(electionService.getElectionsByState(state));
    }
    
    //////////////////////////
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElection(@PathVariable Long id) {
        electionService.deleteElectionById(id);
        return ResponseEntity.noContent().build(); // 204 No Content response on successful delete
    }
    
    //////////////////////////
    
}

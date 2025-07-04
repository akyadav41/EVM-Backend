package com.evs.vote.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.evs.vote.dto.VoterRequestDTO;
import com.evs.vote.entity.VoterRequestEntity;
import com.evs.vote.enums.VoterStatus;
import com.evs.vote.service.VoterService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@EnableMethodSecurity
@RequestMapping("/api/evs/voter")
@Tag(name = "Voter Management", description = "APIs for managing voter ID requests and approvals")
public class VoterController {

    @Autowired
    private VoterService voterService;

    @PreAuthorize("hasRole('USER')")
    @PostMapping("/request-voter-id")
    @Operation(summary = "Request Voter ID", description = "Submit a request to obtain a new voter ID")
    public ResponseEntity<VoterRequestEntity> requestVoterId(@Valid @RequestBody VoterRequestDTO dto) {
        VoterRequestEntity response = voterService.submitVoterRequest(dto);
        return ResponseEntity.ok(response);
    }
    
   ////////////////////////////////////////
    
    @PreAuthorize("hasAnyRole('USER','VOTER')")
    @GetMapping("/getvoterid/{userId}")
    @Operation(summary = "Get Voter ID", description = "Submit a request to see Voter ID")
    public ResponseEntity<List<VoterRequestEntity>> getVoterId(@PathVariable("userId") Long userId) {
        List<VoterRequestEntity> response = voterService.getVoterid(userId);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ELECTORAL_OFFICER','USER','VOTER')")
    @GetMapping("/requests")
    public ResponseEntity<List<VoterRequestEntity>> getallVoterRequest(){
    	List<VoterRequestEntity> response = voterService.getallRequests();
    	return ResponseEntity.ok(response);
    }
    
    
    //////////////////////////////////////

    
    @PreAuthorize("hasAnyRole('ELECTORAL_OFFICER','ADMIN')")
    @PutMapping("/changeVoterStatus/{userId}/{status}")
    @Operation(summary = "Approve or Reject Voter Request", description = "Approve or reject a voter ID request by its ID")
    public ResponseEntity<VoterRequestEntity> changeVoterStatus(@PathVariable Long userId,
                                                             @PathVariable VoterStatus status) {
        VoterRequestEntity response = voterService.approveRequest(userId, status);
        return ResponseEntity.ok(response);
    }
    
    @PreAuthorize("hasAnyRole('USER','ADMIN','ELECTORAL_OFFICER')")
    @GetMapping("/getStatus/{requestId}")
    public ResponseEntity<Boolean> getStatus(@PathVariable Long requestId) {
		Boolean response = voterService.getStatus(requestId);
		return ResponseEntity.ok(response);
    } 
}


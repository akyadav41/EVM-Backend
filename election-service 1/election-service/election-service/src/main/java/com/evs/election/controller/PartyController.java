package com.evs.election.controller;

import com.evs.election.dtos.PartyRequestDto;
import com.evs.election.entity.Party;
import com.evs.election.service.PartyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evs/party")
public class PartyController {

    @Autowired
    private PartyService partyService;

    // Create a new party
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Party> createParty(@RequestBody PartyRequestDto partyRequestDto) {
        Party createdParty = partyService.createParty(partyRequestDto);
        return ResponseEntity.ok(createdParty);
    }

    // Get all parties
    //@PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/getall")
    public ResponseEntity<List<Party>> getAllParties() {
        return ResponseEntity.ok(partyService.getAllParties());
    }

    // Get party by ID
    @PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/{id}")
    public ResponseEntity<Party> getPartyById(@PathVariable Long id) {
        return ResponseEntity.ok(partyService.getPartyById(id));
    }

    // Get parties by election ID
    @PreAuthorize("hasAnyRole('ADMIN','USER','VOTER')")
    @GetMapping("/by-election")
    public ResponseEntity<List<Party>> getPartiesByElection(@RequestParam Long electionId) {
        return ResponseEntity.ok(partyService.getPartiesByElectionId(electionId));
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElection(@PathVariable Long id) {
        partyService.deletePartyById(id);
        return ResponseEntity.noContent().build(); // 204 No Content response on successful delete
    }

}

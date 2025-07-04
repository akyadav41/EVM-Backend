package com.evs.election.service;

import java.util.List;

import com.evs.election.dtos.PartyRequestDto;
import com.evs.election.entity.Party;

public interface PartyService {

	Party createParty(PartyRequestDto partyRequestDto);

	List<Party> getAllParties();

	Party getPartyById(Long id);

	List<Party>getPartiesByElectionId(Long electionId);

    void deletePartyById(Long id);

}

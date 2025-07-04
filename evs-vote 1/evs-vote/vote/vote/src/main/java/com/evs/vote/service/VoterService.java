package com.evs.vote.service;

import java.util.List;

import com.evs.vote.dto.VoterRequestDTO;
import com.evs.vote.entity.VoterRequestEntity;
import com.evs.vote.enums.VoterStatus;

public interface VoterService {
	VoterRequestEntity submitVoterRequest(VoterRequestDTO dto) ;
    VoterRequestEntity approveRequest(Long requestId, VoterStatus status);
    Boolean getStatus(Long requestId);
	List<VoterRequestEntity> getVoterid(Long userId);
	List<VoterRequestEntity> getallRequests();

}

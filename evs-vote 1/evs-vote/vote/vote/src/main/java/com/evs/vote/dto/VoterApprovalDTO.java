package com.evs.vote.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VoterApprovalDTO {
	private Long requestId;
    private boolean approved;
    private String officerRemarks;
}

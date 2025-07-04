package com.evs.election.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PartyRequestDto {
	

	    @NotBlank(message = "Party name is required")
	    private String name;

	    @NotBlank(message = "Leader name is required")
	    private String leader;

	    @NotBlank(message = "Symbol url is required")
	    private String symbolUrl;
	   
}

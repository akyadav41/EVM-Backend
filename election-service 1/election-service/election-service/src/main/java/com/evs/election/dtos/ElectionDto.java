package com.evs.election.dtos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ElectionDto {
    
	@JsonProperty(access = Access.READ_ONLY)
	private Long id;

    private String name;

    @NotBlank
    private String state;

    @NotBlank
    private String constituency;

    @Future(message = "Scheduled date must be in the future")
    private LocalDate scheduledDate;

    @JsonProperty(access = Access.READ_ONLY)
    private LocalDate declaredDate;

    @JsonProperty(access = Access.READ_ONLY)
    private List<Long>candidateIds=new ArrayList<>();
    
}

package com.evs.election.dtos;

import java.time.LocalDate;
import java.util.List;

import com.evs.election.entity.Candidate;
import com.evs.election.entity.Election;
import com.evs.election.entity.Party;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CandidateReqDto {
	


    @NotBlank(message = "Candidate name is required")
    private String name;

    @NotBlank(message = "Address is required")
    private String address;

    @Min(value = 25, message = "Candidate must be at least 25 years old")
    private int age;

    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @Pattern(regexp = "\\d{12}", message = "Aadhaar number must be 12 digits")
    private String aadhaarNumber;

    @NotBlank(message = "Party name is required")
    private String partyName;
    
    @NotBlank(message = "ElectionName name is required")
    private String electionName;



}

package com.evs.election.apiresponse;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ElectionResponseDto {

	private Long id;

    private String name;

    private String state;

    private String constituency;

    private LocalDate scheduledDate;

    private LocalDate declaredDate;
    
//    Map<String,Long>partyWiseVoteMap=new HashMap<>();

}

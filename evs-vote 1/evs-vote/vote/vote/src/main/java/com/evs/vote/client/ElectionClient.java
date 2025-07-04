package com.evs.vote.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.evs.vote.dto.ElectionDto;


@FeignClient(name="election-service")
public interface ElectionClient {
	
	 @GetMapping("/api/evs/election/{id}")
	    public ResponseEntity<ElectionDto> getElectionById(@PathVariable Long id) ;

}

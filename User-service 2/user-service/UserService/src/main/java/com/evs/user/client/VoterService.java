package com.evs.user.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="voter-service")
public interface VoterService {

	@GetMapping("/getStatus/{requestId}")
	ResponseEntity<Boolean> getStatus(@PathVariable Long requestId);
}

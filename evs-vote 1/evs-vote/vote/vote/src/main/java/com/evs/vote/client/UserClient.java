package com.evs.vote.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import com.evs.vote.enums.VoterStatus;



@FeignClient(name = "user-service" ,url="http://localhost:8081/api/evs/user", configuration = FeignClientConfig.class)
public interface UserClient {

	@PutMapping("/{userId}/{status}")
	public ResponseEntity<?> changeRoleBasedUponTheVoterStatus(@PathVariable Long userId, @PathVariable VoterStatus status );
	
	
}

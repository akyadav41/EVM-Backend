package com.evs.vote.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evs.vote.entity.VoterRequestEntity;
import com.evs.vote.enums.VoterStatus;

@Repository
public interface VoterRepository extends JpaRepository<VoterRequestEntity, Long> {
    Optional<VoterRequestEntity> findByUserId(Long userId);
    Optional<VoterRequestEntity> findByAadhaarNumber(String aadhaarNumber);
	boolean existsByVoterId(String voterId);
	boolean existsByVoterIdAndStatus(String voterId, VoterStatus approved);
	

    @Query("SELECT v FROM VoterRequestEntity v WHERE v.userId = :userId")
	List<VoterRequestEntity> findVoterRequestEntityByuser_id(Long userId);
	
}
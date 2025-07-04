package com.evs.vote.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.evs.vote.dto.CandidateVoteCountDTO;
import com.evs.vote.entity.VoteEntity;

@Repository
public interface VoteRepository extends JpaRepository<VoteEntity, Long>{
	
	List<VoteEntity> findByVoterId(String voterId);
	List<VoteEntity> findByElectionId(Long electionId);
	
	@Query("SELECT new com.evs.vote.dto.CandidateVoteCountDTO(v.candidateId, COUNT(v.voteId)) " +
	           "FROM VoteEntity v WHERE v.electionId = :electionId GROUP BY v.candidateId")
	    List<CandidateVoteCountDTO> findCandidateVoteCountsByElectionId(@Param("electionId") Long electionId);
	
	boolean existsByCandidateId(Long candidateId);
	}
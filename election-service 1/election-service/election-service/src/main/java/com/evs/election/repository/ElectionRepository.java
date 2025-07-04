package com.evs.election.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.evs.election.entity.Election;
@Repository
public interface ElectionRepository extends JpaRepository<Election, Long> {

	Election findByName(String electionName);

	List<Election> findByStateIgnoreCase(String state);
	
	

}

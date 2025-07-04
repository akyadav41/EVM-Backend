package com.evs.election.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.evs.election.entity.Candidate;
import com.evs.election.entity.Election;
import com.evs.election.entity.Party;
@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {

	Optional<Candidate> findByPartyAndElection(Party party, Election election);

	List<Candidate> findByElection(Election election);

}

package com.evs.election.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.evs.election.entity.Election;
import com.evs.election.entity.Party;

@Repository
public interface PartyRepository extends JpaRepository<Party, Long> {

	Party getByName(String partyName);

	Optional<Party> findByName(String name );

}

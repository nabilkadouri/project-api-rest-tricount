package com.hb.cda.projetrest.repository;

import com.hb.cda.projetrest.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ParticipantRepository extends JpaRepository<Participant, String> {
    Optional<Participant> findByEmail(String email);

    Optional<Participant> findByName(String name);
}

package com.hb.cda.projetrest.repository;

import com.hb.cda.projetrest.model.Tricount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TricountRepository extends JpaRepository<Tricount,String> {

    Optional<Tricount>findByTitle(String title);

    List<Tricount> findByParticipants_Name(String name);
}

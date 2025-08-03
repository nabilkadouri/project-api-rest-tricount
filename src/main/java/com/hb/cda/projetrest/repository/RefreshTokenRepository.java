package com.hb.cda.projetrest.repository;

import com.hb.cda.projetrest.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {
    @Modifying
    @Query("DELETE FROM RefreshToken r WHERE r.expiredAt < current_date")
    void deleteExpired();

    @Modifying
    @Query("DELETE FROM RefreshToken r WHERE r.participant = :participant")
    void deleteByParticipant();
}

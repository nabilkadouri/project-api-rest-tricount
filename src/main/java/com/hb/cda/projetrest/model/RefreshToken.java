package com.hb.cda.projetrest.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private LocalDateTime expiredAt;

    @ManyToOne
    private Participant participant;

    public RefreshToken() {
    }

    public RefreshToken(String id, LocalDateTime expiredAt, Participant participant) {
        this.id = id;
        this.expiredAt = expiredAt;
        this.participant = participant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(LocalDateTime expiredAt) {
        this.expiredAt = expiredAt;
    }

    public Participant getParticipant() {
        return participant;
    }

    public void setParticipant(Participant participant) {
        this.participant = participant;
    }

    public boolean isExpired() {
        return  expiredAt.isBefore(LocalDateTime.now());
    }
}

package com.hb.cda.projetrest.controller.dto;


public class LoginResponseDTO {

    private String token;
    private ParticipantSimpleDTO participant;

    public LoginResponseDTO(String token, ParticipantSimpleDTO participant) {
        this.token = token;
        this.participant = participant;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public ParticipantSimpleDTO getParticipant() {
        return participant;
    }

    public void setParticipant(ParticipantSimpleDTO participant) {
        this.participant = participant;
    }
}

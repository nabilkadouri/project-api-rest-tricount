package com.hb.cda.projetrest.business.exception;

public class ParticipantAlreadyExistsException extends BusinessException{
    public ParticipantAlreadyExistsException() {
        super("Participant already exists");
    }
}

package com.hb.cda.projetrest.business.exception;

public class TricountAlreadyExistsException extends BusinessException{
    public TricountAlreadyExistsException() {
        super("Tricount already exists");
    }
}

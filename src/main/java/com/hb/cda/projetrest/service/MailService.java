package com.hb.cda.projetrest.service;

import com.hb.cda.projetrest.model.Participant;

public interface MailService {

    void sendEmailValidation(Participant participant, String token);
}

package com.hb.cda.projetrest.business;


import com.hb.cda.projetrest.model.Participant;

public interface AccountBusiness {

    Participant register(Participant participant);
    void activateUser(String token);
}

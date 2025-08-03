package com.hb.cda.projetrest.business;


import com.hb.cda.projetrest.model.Participant;

import java.util.List;

public interface ParticipantBusiness {
    List<Participant> getAllParticipantsByTricount(String title);
}

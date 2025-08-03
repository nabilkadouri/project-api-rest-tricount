package com.hb.cda.projetrest.business;

import com.hb.cda.projetrest.model.Tricount;

import java.util.List;

public interface TricountBusiness {
    Tricount createTricount (Tricount tricount, String creatorName);

    List<Tricount> getAllTricoutsByParticipant(String name);

    Tricount addParticipantToTricount(String tricountId, String participantName);

}

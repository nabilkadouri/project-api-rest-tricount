package com.hb.cda.projetrest.business.impl;

import com.hb.cda.projetrest.business.ParticipantBusiness;
import com.hb.cda.projetrest.business.exception.BusinessException;
import com.hb.cda.projetrest.business.exception.ParticipantAlreadyExistsException;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.model.Tricount;
import com.hb.cda.projetrest.repository.ParticipantRepository;
import com.hb.cda.projetrest.repository.TricountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ParticipantBusinessImpl implements ParticipantBusiness {

    private ParticipantRepository participantRepository;
    private TricountRepository tricountRepository;

    public ParticipantBusinessImpl(ParticipantRepository participantRepository, TricountRepository tricountRepository) {
        this.participantRepository = participantRepository;
        this.tricountRepository = tricountRepository;
    }

    @Override
    public List<Participant> getAllParticipantsByTricount(String title) {
        Tricount tricount = tricountRepository.findByTitle(title)
                .orElseThrow(() -> new BusinessException("Tricount non trouvé pour le titre : " + title));
        return tricount.getParticipants();
    }
}

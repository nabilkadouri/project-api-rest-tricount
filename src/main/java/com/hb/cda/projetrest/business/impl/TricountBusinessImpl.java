package com.hb.cda.projetrest.business.impl;

import com.hb.cda.projetrest.business.TricountBusiness;
import com.hb.cda.projetrest.business.exception.BusinessException;
import com.hb.cda.projetrest.business.exception.TricountAlreadyExistsException;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.model.Tricount;
import com.hb.cda.projetrest.repository.ParticipantRepository;
import com.hb.cda.projetrest.repository.TricountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TricountBusinessImpl implements TricountBusiness {

    private TricountRepository tricountRepository;
    private ParticipantRepository participantRepository;

    public TricountBusinessImpl(TricountRepository tricountRepository, ParticipantRepository participantRepository) {
        this.tricountRepository = tricountRepository;
        this.participantRepository = participantRepository;
    }

    @Override
    public Tricount createTricount(Tricount tricount, String creatorName) throws TricountAlreadyExistsException {
        if(tricountRepository.findByTitle(tricount.getTitle()).isPresent()) {
            throw new TricountAlreadyExistsException();
        }
        Participant creator = participantRepository.findByName(creatorName)
                .orElseThrow(() -> new BusinessException("Créateur non trouvé"));

        tricount.addParticipant(creator);

        Tricount newTricount = tricountRepository.save(tricount);

        return newTricount;
    }

    @Override
    public List<Tricount> getAllTricoutsByParticipant(String name) {
        return  tricountRepository.findByParticipants_Name(name);
    }


    @Override
    public Tricount addParticipantToTricount(String tricoundId, String participantName) {
        Tricount tricount = tricountRepository.findById(tricoundId)
                .orElseThrow(() -> new BusinessException("Tricount non trouvé"));

        Participant participant = participantRepository.findByName(participantName)
                .orElseThrow(() -> new BusinessException("Participant non trouvé"));

        tricount.addParticipant(participant);
        return tricountRepository.save(tricount);
    }
}

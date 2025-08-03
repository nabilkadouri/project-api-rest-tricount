package com.hb.cda.projetrest.controller;

import com.hb.cda.projetrest.business.ParticipantBusiness;
import com.hb.cda.projetrest.controller.dto.ParticipantRegisterRequestDTO;
import com.hb.cda.projetrest.controller.dto.ParticipantResponseDTO;
import com.hb.cda.projetrest.controller.dto.ParticipantSimpleDTO;
import com.hb.cda.projetrest.controller.dto.mapper.ParticipantMapper;
import com.hb.cda.projetrest.model.Participant;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private ParticipantBusiness participantBusiness;
    private ParticipantMapper participantMapper;

    public ParticipantController(ParticipantBusiness participantBusiness, ParticipantMapper participantMapper) {
        this.participantBusiness = participantBusiness;
        this.participantMapper = participantMapper;
    }


    @GetMapping("/tricount/{title}")
    @ResponseStatus(HttpStatus.OK)
    public List<ParticipantResponseDTO> getBytricountTitle(@PathVariable String title){
        List<Participant> participants = participantBusiness.getAllParticipantsByTricount(title);

        return participants.stream()
                .map(participantMapper::convertToDTO)
                .toList();
    }
}

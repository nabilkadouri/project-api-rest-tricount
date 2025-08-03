package com.hb.cda.projetrest.controller;

import com.hb.cda.projetrest.business.TricountBusiness;
import com.hb.cda.projetrest.controller.dto.TricountRequestDTO;
import com.hb.cda.projetrest.controller.dto.TricountResponseDTO;
import com.hb.cda.projetrest.controller.dto.mapper.TricountMapper;
import com.hb.cda.projetrest.model.Tricount;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tricounts")
public class TricountController {

    private TricountBusiness tricountBusiness;
    private TricountMapper tricountMapper;

    public TricountController(TricountBusiness tricountBusiness, TricountMapper tricountMapper) {
        this.tricountBusiness = tricountBusiness;
        this.tricountMapper = tricountMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TricountResponseDTO createTricount(@Valid @RequestBody TricountRequestDTO dto) {
        Tricount newTricount = tricountMapper.convertToEntity(dto);

        Tricount savedTricount = tricountBusiness.createTricount(newTricount,dto.getCreatorName());

        return tricountMapper.toDto(savedTricount);
    }

    @PutMapping("/{tricountId}/participants/{participantName}")
    @ResponseStatus(HttpStatus.OK)
    public TricountResponseDTO addParticipant(
            @PathVariable String tricountId,
            @PathVariable String participantName
    ) {

        Tricount updatedTricount = tricountBusiness.addParticipantToTricount(tricountId, participantName);
        return tricountMapper.toDto(updatedTricount);
    }

    @GetMapping("/participant/{name}")
    @ResponseStatus(HttpStatus.OK)
    public List<TricountResponseDTO> getByParticipant(@PathVariable String name) {
        List<Tricount> tricounts = tricountBusiness.getAllTricoutsByParticipant(name);

        return tricounts.stream()
                .map(tricountMapper::toDto)
                .toList();
    }




}

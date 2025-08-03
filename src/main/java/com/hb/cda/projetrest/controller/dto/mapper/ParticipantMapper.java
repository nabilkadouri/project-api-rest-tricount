package com.hb.cda.projetrest.controller.dto.mapper;

import com.hb.cda.projetrest.controller.dto.ParticipantRegisterRequestDTO;
import com.hb.cda.projetrest.controller.dto.ParticipantResponseDTO;
import com.hb.cda.projetrest.controller.dto.ParticipantSimpleDTO;
import com.hb.cda.projetrest.controller.dto.TricountSimpleDTO;
import com.hb.cda.projetrest.model.Participant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {TricountSimpleDTO.class, ExpenseMapper.class})
public interface ParticipantMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tricounts", ignore = true)
    @Mapping(target = "expenses", ignore = true)
    Participant convertToEntity (ParticipantRegisterRequestDTO requestDTO);


    @Mapping(source = "tricounts", target = "tricounts")
    @Mapping(source = "expenses", target = "expenses")
    ParticipantResponseDTO convertToDTO(Participant participant);

    ParticipantSimpleDTO convertToSimpleDTO(Participant participant);


}

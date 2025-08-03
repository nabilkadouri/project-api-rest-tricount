package com.hb.cda.projetrest.controller.dto.mapper;

import com.hb.cda.projetrest.controller.dto.ExpenseRequestDTO;
import com.hb.cda.projetrest.controller.dto.ExpenseResponseDTO;
import com.hb.cda.projetrest.model.Expense;
import com.hb.cda.projetrest.model.Participant;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExpenseMapper {


    // Méthode pour convertir un Participant en son nom (String)
    default String participantToName(Participant participant) {
        if (participant == null) {
            return null;
        }
        return participant.getName();
    }

    // Méthode pour mapper la liste de Participants vers une liste de String
    default List<String> mapBeneficiaries(List<Participant> participants) {
        if (participants == null) {
            return null;
        }
        return participants.stream()
                .map(this::participantToName)
                .toList();
    }

    @Mapping(source = "payer.name", target = "payer" )
    @Mapping(source = "tricount.id", target = "tricountId")
    @Mapping(source = "beneficiaries", target = "beneficiaryNames")
    ExpenseResponseDTO toDto(Expense expense);

    Expense converToEntity(ExpenseRequestDTO requestDTO);

    List<ExpenseResponseDTO> toResponseList(List<Expense> expenses);


}

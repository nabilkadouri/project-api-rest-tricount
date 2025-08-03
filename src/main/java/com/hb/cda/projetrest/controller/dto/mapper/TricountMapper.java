package com.hb.cda.projetrest.controller.dto.mapper;


import com.hb.cda.projetrest.controller.dto.TricountRequestDTO;
import com.hb.cda.projetrest.controller.dto.TricountResponseDTO;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.model.Tricount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = ExpenseMapper.class)
public interface TricountMapper {


    @Mapping(source = "createdAt", target = "createdAt")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "expenses", target = "expenses")
    TricountResponseDTO toDto(Tricount tricount);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDate.now())")
    @Mapping(target = "participants", ignore = true)
    @Mapping(target = "expenses", ignore = true)
    Tricount convertToEntity(TricountRequestDTO requestDTO);
}


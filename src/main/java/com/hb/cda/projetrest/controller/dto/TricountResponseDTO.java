package com.hb.cda.projetrest.controller.dto;

import java.time.LocalDate;
import java.util.List;

public class TricountResponseDTO {
    private String id;
    private LocalDate createdAt;
    private String title;
    private String description;
    private List<ParticipantSimpleDTO> participants;
    private List<ExpenseResponseDTO> expenses;

    public TricountResponseDTO() {
    }

    public TricountResponseDTO(String id, LocalDate createdAt, String title, String description, List<ParticipantSimpleDTO> participants, List<ExpenseResponseDTO> expenses) {
        this.id = id;
        this.createdAt = createdAt;
        this.title = title;
        this.description = description;
        this.participants = participants;
        this.expenses = expenses;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public List<ExpenseResponseDTO> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<ExpenseResponseDTO> expenses) {
        this.expenses = expenses;
    }

    public List<ParticipantSimpleDTO> getParticipants() {
        return participants;
    }

    public void setParticipants(List<ParticipantSimpleDTO> participants) {
        this.participants = participants;
    }
}

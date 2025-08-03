package com.hb.cda.projetrest.controller.dto;

import java.util.List;

public class ParticipantResponseDTO {
    private String id;
    private String name;
    private String email;
    private List<TricountSimpleDTO> tricounts;
    private List<ExpenseResponseDTO> expenses;

    public ParticipantResponseDTO() {
    }

    public ParticipantResponseDTO(String id, String name, String email, List<TricountSimpleDTO> tricounts, List<ExpenseResponseDTO> expenses) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.tricounts = tricounts;
        this.expenses = expenses;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<ExpenseResponseDTO> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<ExpenseResponseDTO> expenses) {
        this.expenses = expenses;
    }

    public List<TricountSimpleDTO> getTricounts() {
        return tricounts;
    }

    public void setTricounts(List<TricountSimpleDTO> tricounts) {
        this.tricounts = tricounts;
    }
}



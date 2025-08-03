package com.hb.cda.projetrest.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private LocalDate createdAt;
    private String description;
    private Double amount;

    @ManyToOne
    @JoinColumn(name = "payer_id")
    private Participant payer;

    @ManyToOne
    @JoinColumn(name = "tricount_id")
    private Tricount tricount;

    @ManyToMany
    @JoinTable(
            name = "expense_beneficiaries",
            joinColumns = @JoinColumn(name = "expense_id"),
            inverseJoinColumns = @JoinColumn(name = "participant_id")
    )
    private List<Participant> beneficiaries = new ArrayList<>();

    public Expense() {
    }

    public Expense(LocalDate createdAt, String description, Double amount) {
        this.createdAt = createdAt;
        this.description = description;
        this.amount = amount;
    }

    public Expense(String id, LocalDate createdAt, String description, Double amount) {
        this.id = id;
        this.createdAt = createdAt;
        this.description = description;
        this.amount = amount;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Participant getPayer() {
        return payer;
    }

    public void setPayer(Participant payer) {
        this.payer = payer;
    }

    public Tricount getTricount() {
        return tricount;
    }

    public void setTricount(Tricount tricount) {
        this.tricount = tricount;
    }

    public List<Participant> getBeneficiaries() {
        return beneficiaries;
    }

    public void setBeneficiaries(List<Participant> beneficiaries) {
        this.beneficiaries = beneficiaries;
    }
}

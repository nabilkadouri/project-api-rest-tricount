package com.hb.cda.projetrest.controller.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.List;

public class ExpenseRequestDTO {
    @NotBlank(message = "Date de la dépense obligatoire")
    private LocalDate createdAt;

    @NotBlank(message = "Description de la dépense obligatoire")
    private String description;

    @NotBlank(message = "Montant de la dépense obligatoire")
    private String amount;

    private String payerName;

    private List<String> beneficiaryNames;

    public ExpenseRequestDTO() {
    }

    public ExpenseRequestDTO(LocalDate createdAt, String description, String amount, String payerName, List<String> beneficiaryNames) {
        this.createdAt = createdAt;
        this.description = description;
        this.amount = amount;
        this.payerName = payerName;
        this.beneficiaryNames = beneficiaryNames;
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

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getPayerName() {
        return payerName;
    }

    public void setPayerName(String payerName) {
        this.payerName = payerName;
    }

    public List<String> getBeneficiaryNames() {
        return beneficiaryNames;
    }

    public void setBeneficiaryNames(List<String> beneficiaryNames) {
        this.beneficiaryNames = beneficiaryNames;
    }
}

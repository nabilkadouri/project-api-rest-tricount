package com.hb.cda.projetrest.controller.dto;

import java.util.List;

public class ExpenseResponseDTO {
    private String id;
    private String description;
    private Double amount;
    private String payer;
    private String tricountId;
    private String payerName;
    private List<String> beneficiaryNames;

    public ExpenseResponseDTO() {
    }

    public ExpenseResponseDTO(String id, String description, Double amount, String payer, String tricountId, String payerName, List<String> beneficiaryNames) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.payer = payer;
        this.tricountId = tricountId;
        this.payerName = payerName;
        this.beneficiaryNames = beneficiaryNames;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getPayer() {
        return payer;
    }

    public void setPayer(String payer) {
        this.payer = payer;
    }

    public String getTricountId() {
        return tricountId;
    }

    public void setTricountId(String tricountId) {
        this.tricountId = tricountId;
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

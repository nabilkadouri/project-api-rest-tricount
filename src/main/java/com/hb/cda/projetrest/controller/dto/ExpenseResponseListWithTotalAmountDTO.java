package com.hb.cda.projetrest.controller.dto;

import java.util.List;

public class ExpenseResponseListWithTotalAmountDTO {
    private List<ExpenseResponseDTO> expense;
    private Double totalAmount;

    public ExpenseResponseListWithTotalAmountDTO() {
    }

    public ExpenseResponseListWithTotalAmountDTO(List<ExpenseResponseDTO> expense, Double totalAmount) {
        this.expense = expense;
        this.totalAmount = totalAmount;
    }

    public List<ExpenseResponseDTO> getExpense() {
        return expense;
    }

    public void setExpense(List<ExpenseResponseDTO> expense) {
        this.expense = expense;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}

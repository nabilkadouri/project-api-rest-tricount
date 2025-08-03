package com.hb.cda.projetrest.business;

import com.hb.cda.projetrest.controller.dto.ExpenseRequestDTO;
import com.hb.cda.projetrest.model.Expense;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.model.Tricount;

import java.util.List;

public interface ExpenseBusiness {

    Expense createExpense(Tricount tricount, Participant payer, List<Participant> beneficiaries, String description, Double amount);

    List<Expense> getExpensesByTricount(String tricountId);
}

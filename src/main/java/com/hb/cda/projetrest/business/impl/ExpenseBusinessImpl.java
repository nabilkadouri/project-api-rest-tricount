package com.hb.cda.projetrest.business.impl;

import com.hb.cda.projetrest.business.ExpenseBusiness;
import com.hb.cda.projetrest.model.Expense;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.model.Tricount;
import com.hb.cda.projetrest.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseBusinessImpl implements ExpenseBusiness {

    private ExpenseRepository expenseRepository;

    public ExpenseBusinessImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    @Transactional
    public Expense createExpense(Tricount tricount, Participant payer, List<Participant> beneficiaries, String description, Double amount) {
        // Crée l'entité Expense et l'initialise avec les paramètres
        Expense expense = new Expense();
        expense.setDescription(description);
        expense.setAmount(amount);
        expense.setTricount(tricount);
        expense.setPayer(payer);
        expense.setBeneficiaries(beneficiaries);
        expense.setCreatedAt(LocalDate.now());

        return expenseRepository.save(expense);
    }

    @Override
    public List<Expense> getExpensesByTricount(String tricountId) {
        return expenseRepository.findByTricountId(tricountId);
    }
}

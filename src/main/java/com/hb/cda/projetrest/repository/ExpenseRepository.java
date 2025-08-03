package com.hb.cda.projetrest.repository;

import com.hb.cda.projetrest.model.Expense;
import com.hb.cda.projetrest.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ExpenseRepository extends JpaRepository<Expense,String> {
    List<Expense> findByPayerAndAmountGreaterThan(Participant payer, Double amount);
    List<Expense> findByPayerAndAmountLessThan(Participant payer, Double amount);
    List<Expense> findByTricountId(String tricountId);

}

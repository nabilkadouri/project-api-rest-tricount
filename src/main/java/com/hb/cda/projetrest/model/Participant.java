package com.hb.cda.projetrest.model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
public class Participant implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @ManyToMany(mappedBy = "participants")
    List<Tricount> tricounts =new ArrayList<>();

    @OneToMany(mappedBy = "payer")
    List<Expense> expenses = new ArrayList<>();

    @ManyToMany(mappedBy = "beneficiaries")
    private List<Expense> expensesAsBeneficiary = new ArrayList<>();

    public Participant() {
    }

    public Participant(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;

    }

    public Participant(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Tricount> getTricounts() {
        return tricounts;
    }

    public void setTricounts(List<Tricount> tricounts) {
        this.tricounts = tricounts;
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<Expense> expenses) {
        this.expenses = expenses;
    }

    public void addTricount(Tricount tricount) {
        if(!tricounts.contains(tricount)) {
            tricounts.add(tricount);
        }
        if (!tricount.getParticipants().contains(this)) {
            tricount.getParticipants().add(this);
        }
    }

    public void removeTricount(Tricount tricount) {
        if(tricounts.contains(tricount)) {
            tricounts.remove(tricount);
        }
        if(tricount.getParticipants().contains(this)) {
            tricount.getParticipants().remove(this);
        }
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    public List<Expense> getExpensesAsBeneficiary() {
        return expensesAsBeneficiary;
    }

    public void setExpensesAsBeneficiary(List<Expense> expensesAsBeneficiary) {
        this.expensesAsBeneficiary = expensesAsBeneficiary;
    }

    @Override
    public String getUsername() {
        return email;
    }


}

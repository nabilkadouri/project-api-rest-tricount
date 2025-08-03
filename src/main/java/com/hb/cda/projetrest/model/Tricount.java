package com.hb.cda.projetrest.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Tricount {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private LocalDate createdAt;

    @Column(nullable = false)
    private String title;

    private String description;

    @OneToMany(mappedBy = "tricount", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Expense> expenses = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "tricount_participants",
            joinColumns = @JoinColumn(name = "tricount_id"),
            inverseJoinColumns = @JoinColumn(name = "participant_id")
    )
    private List<Participant> participants = new ArrayList<>();

    public Tricount() {
    }

    public Tricount(String title, String description) {
        this.createdAt = LocalDate.now();
        this.title = title;
        this.description = description;
    }

    public Tricount(String id, LocalDate createdAt, String title, String description) {
        this.id = id;
        this.createdAt = LocalDate.now();
        this.title = title;
        this.description = description;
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

    public List<Expense> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<Expense> expenses) {
        this.expenses = expenses;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    public void addParticipant(Participant participant) { if(!participants.contains(participant)){
        this.participants.add(participant);
        if(!participant.getTricounts().contains(this)) {
            participant.getTricounts().add(this);
        }
    }
    }

    public void removeParticipant(Participant participant) {
        if(participants.contains(participant)){
            participants.remove(participant);
        }
        if(!participant.getTricounts().contains(this)) {
            participant.getTricounts().remove(this);
        }
    }

    public void addExpense(Expense expense) {
        if(!expenses.contains(expense)) {
            expenses.add(expense);
            expense.setTricount(this);
        }
    }

    public void removeExpense(Expense expense) {
        if(expenses.contains(expense)) {
            expenses.remove(expense);
            expense.setTricount(null);
        }
    }
}

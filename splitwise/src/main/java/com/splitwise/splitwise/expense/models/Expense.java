package com.splitwise.splitwise.expense.models;

import com.splitwise.splitwise.group.models.Group;
import com.splitwise.splitwise.models.BaseModel;
import com.splitwise.splitwise.user.model.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class Expense extends BaseModel {
    private String description;
    private Double amount;

    @ManyToOne
    private User createdBy;

    // Expense 1:M expenseUser
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "expense")
    List<ExpenseUser> expenseUsers;
    // Expense M:1 Group
    @ManyToOne
    private Group group;
    @Enumerated(EnumType.ORDINAL)
    private ExpenseType expenseType;
}
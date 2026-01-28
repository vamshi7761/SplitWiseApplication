package com.splitwise.splitwise.expense.models;

import com.splitwise.splitwise.models.BaseModel;
import com.splitwise.splitwise.user.model.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ExpenseUser extends BaseModel {
    @ManyToOne
    private Expense expense;
    @ManyToOne
    private User user;
    @Enumerated(EnumType.ORDINAL)
    private ExpenseUserType expenseUserType;
    private Double amount;
}
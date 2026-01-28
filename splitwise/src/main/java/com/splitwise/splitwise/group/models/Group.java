package com.splitwise.splitwise.group.models;

import com.splitwise.splitwise.expense.models.Expense;
import com.splitwise.splitwise.models.BaseModel;
import com.splitwise.splitwise.user.model.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "group_splitwise")
public class Group extends BaseModel {

    private  String name;

    @ManyToOne
    private User createdBy;
    // GRoup 1:M Expense
    // Industry standard is to by default use LAZY
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "group")
    private List<Expense> expenseList;
    @Enumerated(EnumType.ORDINAL)
    private GroupType groupType;
}
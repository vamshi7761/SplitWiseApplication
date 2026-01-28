package com.splitwise.splitwise.expense.dto;


import com.splitwise.splitwise.expense.models.ExpenseType;
import lombok.AllArgsConstructor;

import java.util.List;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateExpenseRequest {

    private Long groupId;

    private ExpenseType expenseType;

    private List<ExpenseUserDTO> expenseUsers;
}

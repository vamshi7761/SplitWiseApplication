package com.splitwise.splitwise.expense.dto;


import com.splitwise.splitwise.expense.models.ExpenseType;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseDto {
    private Long id;
    private Long groupId;
    private ExpenseType expenseType;
    private List<ExpenseUserDTO> expenseUsers;
    private Long createdBy;
    private String description;
}


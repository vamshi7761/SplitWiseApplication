package com.splitwise.splitwise.expense.dto;


import com.splitwise.splitwise.expense.models.ExpenseUserType;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseUserDTO {

    private Long userId;

    private ExpenseUserType type; // PAID / HAD_TO_PAY

    private Integer amount; // integer currency, matching your model
}


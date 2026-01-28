package com.splitwise.splitwise.expense.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Transaction {
    Long giverUserId;
    Long receiverUserId;
    Integer amount;
}
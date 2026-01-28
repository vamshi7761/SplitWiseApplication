package com.splitwise.splitwise.expense.strategy;

import com.splitwise.splitwise.expense.models.Transaction;

import java.util.List;
import java.util.Map;

public interface SettleUpStrategy {
    List<Transaction> settleUp(Map<Long, Integer> balanceMap);
}

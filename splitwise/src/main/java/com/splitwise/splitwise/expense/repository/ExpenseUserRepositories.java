package com.splitwise.splitwise.expense.repository;

import com.splitwise.splitwise.expense.models.ExpenseUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseUserRepositories extends JpaRepository<ExpenseUser, Long> {
}
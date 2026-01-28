package com.splitwise.splitwise.expense.repository;
import com.splitwise.splitwise.expense.models.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepositories extends JpaRepository<Expense, Long> {

    List<Expense> findByGroupId(Long groupId);
}
package com.splitwise.splitwise.expense.commandhandler;

import com.splitwise.splitwise.expense.service.ExpenseService;
import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@CommandType(action = "CREATE", entity = "EXPENSE")
@AllArgsConstructor
@Service
public class CreateExpenseCommandHandler implements CommandHandler {

    private final ExpenseService expenseService;

    @Override
    public OutputCommand execute(InputCommand request) {
        return expenseService.createExpense(request);
    }
}
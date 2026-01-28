package com.splitwise.splitwise.expense.commandhandler;

import com.splitwise.splitwise.expense.service.ExpenseService;
import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@CommandType(action = "GET", entity = "EXPENSE")
@AllArgsConstructor
@Service
public class GetExpenseCommandHandler implements CommandHandler {

    private final ExpenseService expenseService;

    @Override
    public OutputCommand execute(InputCommand request) {
        return expenseService.getExpense(request);
    }
}

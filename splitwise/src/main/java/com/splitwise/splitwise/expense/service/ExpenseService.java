package com.splitwise.splitwise.expense.service;


import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;

public interface ExpenseService {

    OutputCommand createExpense(InputCommand request);

    public OutputCommand getExpense(InputCommand request);

    public OutputCommand listByGroup(InputCommand request);

    public OutputCommand updateExpense(InputCommand request);

    public OutputCommand deleteExpense(InputCommand request);

}

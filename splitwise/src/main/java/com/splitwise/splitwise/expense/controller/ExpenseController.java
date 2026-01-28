package com.splitwise.splitwise.expense.controller;

import com.splitwise.splitwise.main.commandhandler.CommandExecutor;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.expense.dto.ExpenseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "api/expenses", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class ExpenseController {

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand createExpense(@RequestBody ExpenseDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("CREATE")
                .entity("EXPENSE")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand updateExpense(@RequestBody ExpenseDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("UPDATE")
                .entity("EXPENSE")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @DeleteMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand deleteExpense(@RequestBody ExpenseDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("DELETE")
                .entity("EXPENSE")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @GetMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand getExpense(@RequestBody ExpenseDto request) {

        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("GET")
                .entity("EXPENSE")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @GetMapping(consumes = MediaType.APPLICATION_JSON_VALUE, path = "/group-expense")
    public OutputCommand listByGroup(@RequestBody ExpenseDto request) {

        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("LIST_BY_GROUP")
                .entity("EXPENSE")
                .build();

        return CommandExecutor.executeCommand(command);
    }
}
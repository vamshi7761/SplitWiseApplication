package com.splitwise.splitwise.main.commandhandler;


import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;

public interface CommandHandler {
    public OutputCommand execute(InputCommand request);
}
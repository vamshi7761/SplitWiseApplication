package com.splitwise.splitwise.group.commandhandler;

import com.splitwise.splitwise.group.service.GroupService;
import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@CommandType(action = "DELETE", entity = "GROUP")
@RequiredArgsConstructor
@Service
public class DeleteGroupCommandHandler implements CommandHandler {

    private final GroupService groupService;

    @Override
    public OutputCommand execute(InputCommand request) {
        return groupService.deleteGroup(request);
    }
}
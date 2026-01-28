package com.splitwise.splitwise.role.commandhandler;

import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.role.service.RoleService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@CommandType(action = "CREATE", entity = "ROLE")
@AllArgsConstructor
@Service
public class CreateRoleCommandHandler implements CommandHandler {

    final RoleService roleService;
    @Override
    public OutputCommand execute(InputCommand request) {
        return roleService.createRole(request);
    }
}

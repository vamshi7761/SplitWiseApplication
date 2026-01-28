package com.splitwise.splitwise.role.commandhandler;

import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.role.service.RoleService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@CommandType(action = "ASSIGN_PERMISSION", entity = "ROLE")
@AllArgsConstructor
@Service
public class AssignPermissionToRoleCommandHandler implements CommandHandler{

    RoleService roleService;

    @Override
    public OutputCommand execute(InputCommand request) {
        return roleService.assignPermissionToRole(request);
    }

}

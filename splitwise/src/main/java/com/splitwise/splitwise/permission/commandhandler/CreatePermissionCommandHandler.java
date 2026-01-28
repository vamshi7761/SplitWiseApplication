package com.splitwise.splitwise.permission.commandhandler;

import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.permission.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@CommandType(action = "CREATE", entity = "PERMISSION")
@RequiredArgsConstructor
@Service
public class CreatePermissionCommandHandler implements CommandHandler {


    final PermissionService permissionService;

    @Override
    public OutputCommand execute(InputCommand request) {
        return permissionService.createPermission(request);
    }
}

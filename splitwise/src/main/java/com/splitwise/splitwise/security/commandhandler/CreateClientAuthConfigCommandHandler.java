package com.splitwise.splitwise.security.commandhandler;

import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.security.service.ClientAuthConfigService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@CommandType(action = "CREATE", entity = "CLIENT_AUTH_CONFIG")
@Service
@AllArgsConstructor
public class CreateClientAuthConfigCommandHandler implements CommandHandler {

    private final ClientAuthConfigService clientAuthConfigService;

    @Override
    public OutputCommand execute(InputCommand request) {

        return clientAuthConfigService.createClientAuthConfig(request);
    }
}

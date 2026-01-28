package com.splitwise.splitwise.security.controller;

import com.splitwise.splitwise.main.commandhandler.CommandExecutor;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.security.model.ClientAuthConfig;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/client-auth-config")
@AllArgsConstructor
public class ClientAuthConfigController {


    @PostMapping
    public OutputCommand createClientAuthConfig(@RequestBody ClientAuthConfig request) {

        InputCommand inputCommand = InputCommand
                .builder()
                .entity("CLIENT_AUTH_CONFIG")
                .action("CREATE")
                .inputData(request)
                .build();

        return CommandExecutor.executeCommand(inputCommand);
    }
}
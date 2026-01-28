package com.splitwise.splitwise.security.service;


import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.security.model.ClientAuthConfig;
import com.splitwise.splitwise.security.repository.ClientAuthConfigRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@CommandType(action = "CREATE", entity = "CLIENT_AUTH_CONFIG")
public class ClientAuthConfigService  {

    private final ClientAuthConfigRepository clientAuthConfigRepository;

    public OutputCommand createClientAuthConfig(InputCommand request) {

        ClientAuthConfig clientAuthConfig = (ClientAuthConfig) request.getInputData();
        ClientAuthConfig savedConfig = clientAuthConfigRepository.save(clientAuthConfig);
        return OutputCommand.builder().outputData(savedConfig).build();

    }

}

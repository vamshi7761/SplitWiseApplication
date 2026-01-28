package com.splitwise.splitwise.user.commandhandler;

import com.splitwise.splitwise.main.commandhandler.CommandHandler;
import com.splitwise.splitwise.main.commandhandler.CommandType;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.user.userservice.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(action = "SIGN_UP", entity = "USER")
public class UserSignUpCommandHandler implements CommandHandler {

    final  UserService userService;

    @Override
    public OutputCommand execute(InputCommand request) {
        return userService.signUp(request);
    }
}
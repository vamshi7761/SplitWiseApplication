package com.splitwise.splitwise.user.userservice;

import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;

public interface UserService {

    public OutputCommand signUp(InputCommand inputCommand);

    public OutputCommand login(InputCommand inputCommand);
}

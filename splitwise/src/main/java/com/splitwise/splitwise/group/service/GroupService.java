package com.splitwise.splitwise.group.service;

import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;

public interface GroupService {
    OutputCommand createGroup(InputCommand request);
    OutputCommand updateGroup(InputCommand request);
    OutputCommand deleteGroup(InputCommand request);
    OutputCommand getGroup(InputCommand request);
    OutputCommand listGroupsByUser(InputCommand request);
    OutputCommand addUserToGroup(InputCommand request);
    OutputCommand removeUserFromGroup(InputCommand request);
}
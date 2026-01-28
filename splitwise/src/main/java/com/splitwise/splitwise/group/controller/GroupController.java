package com.splitwise.splitwise.group.controller;

import com.splitwise.splitwise.main.commandhandler.CommandExecutor;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.group.dto.GroupDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "api/groups", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class GroupController {

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand createGroup(@RequestBody GroupDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("CREATE")
                .entity("GROUP")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand updateGroup(@RequestBody GroupDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("UPDATE")
                .entity("GROUP")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @DeleteMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand deleteGroup(@RequestBody GroupDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("DELETE")
                .entity("GROUP")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @GetMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public OutputCommand getGroup(@RequestBody GroupDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("GET")
                .entity("GROUP")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @GetMapping(consumes = MediaType.APPLICATION_JSON_VALUE, path = "/user-groups")
    public OutputCommand listByUser(@RequestBody GroupDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("LIST_BY_USER")
                .entity("GROUP")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, path = "/add-user")
    public OutputCommand addUserToGroup(@RequestBody GroupDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("ADD_USER")
                .entity("GROUP")
                .build();

        return CommandExecutor.executeCommand(command);
    }

    @DeleteMapping(consumes = MediaType.APPLICATION_JSON_VALUE, path = "/remove-user")
    public OutputCommand removeUserFromGroup(@RequestBody GroupDto request) {
        InputCommand command = InputCommand.builder()
                .inputData(request)
                .action("REMOVE_USER")
                .entity("GROUP")
                .build();

        return CommandExecutor.executeCommand(command);
    }
}
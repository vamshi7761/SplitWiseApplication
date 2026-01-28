package com.splitwise.splitwise.group.dto;

import com.splitwise.splitwise.group.models.GroupType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GroupDto {

    private Long groupId;
    private String groupName;
    private Long createdByUserId;
    private String description;
    private GroupType groupType;
}

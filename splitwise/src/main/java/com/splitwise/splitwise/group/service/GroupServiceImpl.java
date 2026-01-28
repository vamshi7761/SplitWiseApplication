
package com.splitwise.splitwise.group.service;

import com.splitwise.splitwise.group.dto.GroupDto;
import com.splitwise.splitwise.group.models.Group;
import com.splitwise.splitwise.group.models.UserGroup;
import com.splitwise.splitwise.group.repository.GroupRepositories;
import com.splitwise.splitwise.group.repository.UserGroupRepository;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.user.model.User;
import com.splitwise.splitwise.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class GroupServiceImpl implements GroupService {

    private final GroupRepositories groupRepository;
    private final UserRepository userRepository;
    private final UserGroupRepository userGroupRepository;

    /**
     * Create group. Expects GroupDto in InputCommand.inputData.
     * Throws IllegalArgumentException for validation failures.
     */
    @Override
    public OutputCommand createGroup(InputCommand request) {
        GroupDto payload = castDto(request.getInputData());

        if (isBlank(payload.getGroupName())) {
            throw new IllegalArgumentException("Group name is required");
        }
        if (payload.getGroupType() == null) {
            throw new IllegalArgumentException("Group type is required");
        }
        if (payload.getCreatedByUserId() == null) {
            throw new IllegalArgumentException("CreatedBy user id is required");
        }

        User creator = userRepository.findById(payload.getCreatedByUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + payload.getCreatedByUserId()));

        Group group = new Group();
        group.setName(payload.getGroupName());
        group.setGroupType(payload.getGroupType());
        group.setCreatedBy(creator);

        Group saved = groupRepository.save(group);

        // Optional business rule: ensure creator is also a member of the group
        ensureCreatorIsMember(saved, creator);

        return OutputCommand.builder().outputData(toDto(saved)).build();
    }

    /**
     * Update group. Expects GroupDto (with groupId) in InputCommand.inputData.
     * Throws IllegalArgumentException for validation failures.
     */
    @Override
    public OutputCommand updateGroup(InputCommand request) {
        GroupDto payload = castDto(request.getInputData());

        if (payload.getGroupId() == null) {
            throw new IllegalArgumentException("Group id is required");
        }

        Group existing = groupRepository.findById(payload.getGroupId())
                .orElseThrow(() -> new IllegalArgumentException("Group not found with id: " + payload.getGroupId()));

        if (!isBlank(payload.getGroupName())) {
            existing.setName(payload.getGroupName());
        }
        if (payload.getGroupType() != null) {
            existing.setGroupType(payload.getGroupType());
        }
        if (payload.getCreatedByUserId() != null) {
            User newCreator = userRepository.findById(payload.getCreatedByUserId())
                    .orElseThrow(() -> new IllegalArgumentException("Creator user not found with id: " + payload.getCreatedByUserId()));
            existing.setCreatedBy(newCreator);
            ensureCreatorIsMember(existing, newCreator);
        }

        Group saved = groupRepository.save(existing);
        return OutputCommand.builder().outputData(toDto(saved)).build();
    }

    /**
     * Delete group. Expects GroupDto with groupId OR Long groupId in InputCommand.inputData.
     * Throws IllegalArgumentException for validation failures.
     */
    @Override
    public OutputCommand deleteGroup(InputCommand request) {
        Long groupId = extractGroupId(request.getInputData());
        if (groupId == null) {
            throw new IllegalArgumentException("Group id is required");
        }
        if (!groupRepository.existsById(groupId)) {
            throw new IllegalArgumentException("Group not found with id: " + groupId);
        }

        // Remove membership links to avoid FK violations (if cascade not set)
        userGroupRepository.deleteByGroupId(groupId);

        groupRepository.deleteById(groupId);
        return OutputCommand.builder().outputData("Group deleted").build();
    }

    /**
     * Get group by id. Expects GroupDto with groupId OR Long groupId in InputCommand.inputData.
     * Throws IllegalArgumentException for validation failures.
     */
    @Override
    public OutputCommand getGroup(InputCommand request) {
        Long groupId = extractGroupId(request.getInputData());
        if (groupId == null) {
            throw new IllegalArgumentException("Group id is required");
        }

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException("Group not found with id: " + groupId));

        return OutputCommand.builder().outputData(toDto(group)).build();
    }

    /**
     * List groups by user id. Expects Long userId or User with id in InputCommand.inputData.
     * Throws IllegalArgumentException for validation failures.
     */
    @Override
    public OutputCommand listGroupsByUser(InputCommand request) {
        Long userId = extractUserId(request.getInputData());
        if (userId == null) {
            throw new IllegalArgumentException("User id is required");
        }

        List<Group> groups = groupRepository.findAllByMemberUserId(userId);
        List<GroupDto> dtos = groups.stream().map(this::toDto).toList();
        return OutputCommand.builder().outputData(dtos).build();
    }

    /**
     * Add user to group. Expects UserGroup in InputCommand.inputData (or a tiny DTO with ids if you prefer).
     * Throws IllegalArgumentException for validation failures.
     */
    @Override
    public OutputCommand addUserToGroup(InputCommand request) {
        Object payload = request.getInputData();

        Long userId;
        Long groupId;

        if (payload instanceof UserGroup ug) {
            userId = ug.getUser() != null ? ug.getUser().getId() : null;
            groupId = ug.getGroup() != null ? ug.getGroup().getId() : null;
        } else if (payload instanceof GroupMembershipDto gm) {
            userId = gm.userId();
            groupId = gm.groupId();
        } else {
            throw new IllegalArgumentException("Input must be UserGroup or GroupMembershipDto");
        }

        if (userId == null || groupId == null) {
            throw new IllegalArgumentException("User id and Group id are required");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException("Group not found with id: " + groupId));

        if (userGroupRepository.existsByUserIdAndGroupId(userId, groupId)) {
            return OutputCommand.builder().outputData("User already in group").build();
        }

        UserGroup ug = new UserGroup();
        ug.setUser(user);
        ug.setGroup(group);
        UserGroup saved = userGroupRepository.save(ug);

        return OutputCommand.builder().outputData(saved).build();
    }

    /**
     * Remove user from group. Expects UserGroup or GroupMembershipDto in InputCommand.inputData.
     * Throws IllegalArgumentException for validation failures.
     */
    @Override
    public OutputCommand removeUserFromGroup(InputCommand request) {
        Object payload = request.getInputData();

        Long userId;
        Long groupId;

        if (payload instanceof UserGroup ug) {
            userId = ug.getUser() != null ? ug.getUser().getId() : null;
            groupId = ug.getGroup() != null ? ug.getGroup().getId() : null;
        } else if (payload instanceof GroupMembershipDto gm) {
            userId = gm.userId();
            groupId = gm.groupId();
        } else {
            throw new IllegalArgumentException("Input must be UserGroup or GroupMembershipDto");
        }

        if (userId == null || groupId == null) {
            throw new IllegalArgumentException("User id and Group id are required");
        }

        userGroupRepository.deleteByUserIdAndGroupId(userId, groupId);

        return OutputCommand.builder().outputData("User removed from group").build();
    }

    // ----------------------
    // Helpers
    // ----------------------

    private GroupDto castDto(Object input) {
        if (!(input instanceof GroupDto dto)) {
            throw new IllegalArgumentException("Input data must be GroupDto");
        }
        return dto;
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private GroupDto toDto(Group g) {
        GroupDto dto = new GroupDto();
        dto.setGroupId(g.getId());
        dto.setGroupName(g.getName());
        dto.setGroupType(g.getGroupType());
        dto.setCreatedByUserId(g.getCreatedBy() != null ? g.getCreatedBy().getId() : null);
        // Your Group entity doesn't have description; set null or add field to entity if needed.
        dto.setDescription(null);
        return dto;
    }

    private void ensureCreatorIsMember(Group group, User creator) {
        if (group == null || creator == null) return;
        boolean exists = userGroupRepository.existsByUserIdAndGroupId(creator.getId(), group.getId());
        if (!exists) {
            UserGroup ug = new UserGroup();
            ug.setUser(creator);
            ug.setGroup(group);
            userGroupRepository.save(ug);
        }
    }

    private Long extractGroupId(Object input) {
        if (input instanceof GroupDto dto) return dto.getGroupId();
        if (input instanceof Long l) return l;
        if (input instanceof String s) {
            try { return Long.parseLong(s); } catch (NumberFormatException ignored) {}
        }
        if (input instanceof Group g) return g.getId(); // Legacy support
        return null;
    }

    private Long extractUserId(Object input) {
        if (input instanceof Long l) return l;
        if (input instanceof String s) {
            try { return Long.parseLong(s); } catch (NumberFormatException ignored) {}
        }
        if (input instanceof User u) return u.getId(); // Legacy support
        if (input instanceof GroupMembershipDto gm) return gm.userId();
        return null;
    }

    // Small DTO to support add/remove membership with primitives (optional).
    public record GroupMembershipDto(Long userId, Long groupId) {}
}

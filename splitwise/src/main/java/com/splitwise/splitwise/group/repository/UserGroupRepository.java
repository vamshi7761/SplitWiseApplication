package com.splitwise.splitwise.group.repository;


import com.splitwise.splitwise.group.models.UserGroup;
import com.splitwise.splitwise.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {

    List<UserGroup> findByGroupId(Long groupId);

    /**
     * Check if a user-group mapping exists.
     */
    boolean existsByUserIdAndGroupId(Long userId, Long groupId);

    /**
     * Delete a specific user-group mapping.
     */
    @Modifying
    @Query("DELETE FROM UserGroup ug WHERE ug.user.id = :userId AND ug.group.id = :groupId")
    void deleteByUserIdAndGroupId(@Param("userId") Long userId, @Param("groupId") Long groupId);

    /**
     * Delete all user-group mappings for a specific group.
     * Useful before deleting a group to avoid FK violations.
     */
    @Modifying
    @Query("DELETE FROM UserGroup ug WHERE ug.group.id = :groupId")
    void deleteByGroupId(@Param("groupId") Long groupId);

    /**
     * Delete all user-group mappings for a specific user.
     */
    @Modifying
    @Query("DELETE FROM UserGroup ug WHERE ug.user.id = :userId")
    void deleteByUserId(@Param("userId") Long userId);

}

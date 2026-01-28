package com.splitwise.splitwise.group.repository;

import com.splitwise.splitwise.group.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GroupRepositories extends JpaRepository<Group, Long> {


    @Query("""
        SELECT g FROM group_splitwise g
        JOIN UserGroup ug ON ug.group.id = g.id
        WHERE ug.user.id = :userId
    """)
    List<Group> findAllByMemberUserId(@Param("userId") Long userId);

    /**
     * Find all groups created by a specific user.
     */
    List<Group> findByCreatedById(Long createdById);
}

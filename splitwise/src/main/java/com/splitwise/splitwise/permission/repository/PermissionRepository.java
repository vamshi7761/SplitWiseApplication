package com.splitwise.splitwise.permission.repository;

import com.splitwise.splitwise.permission.model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission,Long> {

    boolean existsByPermissionName(String permissionName);
}

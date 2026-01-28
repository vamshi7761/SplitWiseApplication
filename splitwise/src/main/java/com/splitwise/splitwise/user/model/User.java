package com.splitwise.splitwise.user.model;

import com.splitwise.splitwise.main.model.BaseModel;
import com.splitwise.splitwise.role.model.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity(name="bms_user")
@Getter
@Setter
public class User extends BaseModel {

    private String name;

    private String email;

    private String phone;

    @Column(nullable = false)
    private String password;

    @ManyToMany
    private List<Role> role;

}
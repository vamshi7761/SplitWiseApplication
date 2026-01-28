package com.splitwise.splitwise.group.models;

import com.splitwise.splitwise.models.BaseModel;
import com.splitwise.splitwise.user.model.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class UserGroup extends BaseModel {
    // UserGroup M:1 User
    @ManyToOne
    private User user;
    @ManyToOne
    private Group group;
}
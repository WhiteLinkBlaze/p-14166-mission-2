package com.back.domain.user;

import com.back.global.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class SiteUser extends BaseEntity {
    @Column(unique=true)
    private String username;
    private String password;
    @Column(columnDefinition="TEXT",unique=true)
    private String email;
}

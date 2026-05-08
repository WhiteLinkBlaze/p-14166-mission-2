package com.back.domain.user;

import com.back.global.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
public class SiteUser extends BaseEntity {
    @Column(unique=true)
    private String username;
    private String password;
    @Column(columnDefinition="TEXT",unique=true)
    private String email;

    public SiteUser(String username, String email) {
        this.username = username;
        this.email = email;
    }
}

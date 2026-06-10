package com.login.moduel.domain.member.entity;

import com.login.moduel.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
@Table(name = "member")
public class Member extends BaseEntity {

    @Column(name = "email")
    private String email;

    @Column(name = "pw")
    private String password;

    @Column(name = "rt_token")
    private String refreshToken;
}

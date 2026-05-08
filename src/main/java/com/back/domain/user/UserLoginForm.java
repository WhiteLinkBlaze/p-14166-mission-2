package com.back.domain.user;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginForm {
    @NotEmpty(message = "사용자 ID를 작성해주세요.")
    private String username;
    @NotEmpty(message = "비밀번호를 작성해주세요.")
    private String password;
}

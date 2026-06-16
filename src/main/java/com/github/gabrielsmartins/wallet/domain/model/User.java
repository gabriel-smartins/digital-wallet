package com.github.gabrielsmartins.wallet.domain.model;

import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private UserId id;
    private String name;
    private String email;
    private String password;
    private LocalDateTime createdAt;
}

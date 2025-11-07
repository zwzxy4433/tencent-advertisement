package com.zwz.tencentadvertisement.domain.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserRegister {
    private Long id;
    private String openId;
    private String accountId;
    private LocalDateTime registerTime;
    private LocalDateTime createdAt;
}


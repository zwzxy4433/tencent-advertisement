package com.zwz.tencentadvertisement.domain.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdAccount {
    private Long id;
    private String accountId;
    private String advertiserId;
    private String accountName;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}


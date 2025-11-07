package com.zwz.tencentadvertisement.domain.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UserOrder {
    private Long id;
    private String openId;
    private LocalDateTime orderTime;
    private LocalDateTime payTime;
    private BigDecimal orderAmount;
    private Integer orderStatus;
    private LocalDateTime createdAt;
}


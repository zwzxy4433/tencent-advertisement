package com.zwz.tencentadvertisement.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CostOrderDetailRow {
    private LocalDate costDate;
    private String accountId;
    private BigDecimal cost;
    private LocalDate orderDate;
    private BigDecimal amount;
    private Long orderCount;
    private Long orderUserCount;
}


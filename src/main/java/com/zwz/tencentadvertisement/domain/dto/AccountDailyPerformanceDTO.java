package com.zwz.tencentadvertisement.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class AccountDailyPerformanceDTO {
    private LocalDate statDate;
    private String accountId;
    private BigDecimal cost;
    private Long viewCount;
    private Long clickCount;
    private Long registerCount;
    private BigDecimal ctr;
    private BigDecimal cvr;
    private BigDecimal totalCost;
    private BigDecimal lowCvrCost;
    private BigDecimal lowCvrCostRatio;
}


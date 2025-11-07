package com.zwz.tencentadvertisement.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Data
public class CostOrderInfoDTO {
    private LocalDate costDate;
    private String accountId;
    private BigDecimal cost;
    private Map<LocalDate, OrderSnapshot> orderInfo;

    @Data
    public static class OrderSnapshot {
        private BigDecimal amount;
        private Long orderCount;
        private Long orderUserCount;
    }
}


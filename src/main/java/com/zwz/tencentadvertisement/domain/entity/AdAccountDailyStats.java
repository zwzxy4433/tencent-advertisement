package com.zwz.tencentadvertisement.domain.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AdAccountDailyStats {
    private Long id;
    private String accountId;
    private LocalDate statDate;
    private BigDecimal cost;
    private Long viewCount;
    private Long clickCount;
    private Long registerCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}


package com.zwz.tencentadvertisement.controller;

import com.zwz.tencentadvertisement.domain.dto.AccountDailyPerformanceDTO;
import com.zwz.tencentadvertisement.domain.dto.CostOrderInfoDTO;
import com.zwz.tencentadvertisement.service.AdReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reports")
public class AdReportController {

    private final AdReportService adReportService;

    @GetMapping("/account-daily-performance")
    public ResponseEntity<List<AccountDailyPerformanceDTO>> getAccountDailyPerformance() {
        return ResponseEntity.ok(adReportService.listAccountDailyPerformance());
    }

    @GetMapping("/cost-order-details")
    public ResponseEntity<List<CostOrderInfoDTO>> getCostOrderDetails() {
        return ResponseEntity.ok(adReportService.listCostOrderDetails());
    }
}


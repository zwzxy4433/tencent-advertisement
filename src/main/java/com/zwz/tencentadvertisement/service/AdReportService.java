package com.zwz.tencentadvertisement.service;

import com.zwz.tencentadvertisement.domain.dto.AccountDailyPerformanceDTO;
import com.zwz.tencentadvertisement.domain.dto.CostOrderDetailRow;
import com.zwz.tencentadvertisement.domain.dto.CostOrderInfoDTO;
import com.zwz.tencentadvertisement.mapper.AdReportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
@RequiredArgsConstructor
public class AdReportService {

    private final AdReportMapper adReportMapper;

    public List<AccountDailyPerformanceDTO> listAccountDailyPerformance() {
        return adReportMapper.selectAccountDailyPerformance();
    }

    public List<CostOrderInfoDTO> listCostOrderDetails() {
        List<CostOrderDetailRow> rows = adReportMapper.selectCostOrderDetails();
        Map<String, CostOrderInfoDTO> grouped = new LinkedHashMap<>();

        for (CostOrderDetailRow row : rows) {
            if (row == null) {
                continue;
            }
            String key = buildKey(row.getCostDate(), row.getAccountId());
            CostOrderInfoDTO dto = grouped.computeIfAbsent(key, k -> {
                CostOrderInfoDTO target = new CostOrderInfoDTO();
                target.setCostDate(row.getCostDate());
                target.setAccountId(row.getAccountId());
                target.setCost(row.getCost());
                target.setOrderInfo(new TreeMap<>());
                return target;
            });

            LocalDate orderDate = row.getOrderDate();
            if (orderDate != null) {
                CostOrderInfoDTO.OrderSnapshot snapshot = new CostOrderInfoDTO.OrderSnapshot();
                snapshot.setAmount(row.getAmount());
                snapshot.setOrderCount(row.getOrderCount());
                snapshot.setOrderUserCount(row.getOrderUserCount());
                dto.getOrderInfo().put(orderDate, snapshot);
            }
        }

        return new ArrayList<>(grouped.values());
    }

    private String buildKey(LocalDate date, String accountId) {
        return date + "#" + accountId;
    }
}


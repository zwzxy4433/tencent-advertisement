package com.zwz.tencentadvertisement.mapper;

import com.zwz.tencentadvertisement.domain.dto.AccountDailyPerformanceDTO;
import com.zwz.tencentadvertisement.domain.dto.CostOrderDetailRow;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AdReportMapper {

    List<AccountDailyPerformanceDTO> selectAccountDailyPerformance();

    List<CostOrderDetailRow> selectCostOrderDetails();
}


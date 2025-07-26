package com.medical.blood.dto;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class OperationStatsDTO {
    // 设备使用量：设备ID→使用次数
    private Map<String, Integer> deviceUsage;
    // 检测项目分布：项目名称→订单数
    private Map<String, Integer> testItemDistribution;
    // 用户增长趋势：日期→新增用户数（如{"2024-07-01": 10, "2024-07-02": 15}）
    private Map<String, Integer> userGrowthTrend;
    // 日均/月均订单量
    private Integer dailyOrderAvg;
    private Integer monthlyOrderAvg;
    // 总订单金额
    private BigDecimal totalOrderAmount;
}

package com.medical.blood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("test_result")
public class TestResult {
    @TableId(type = IdType.AUTO)
    private Long id;                  // 结果ID
    private Long sampleId;           // 关联样本ID
    private Long userId;             // 关联用户ID
    private String resultData;       // 检测结果（JSON格式）
    private String status;           // 状态：检测中/已出结果
    private Date reportTime;         // 报告时间
    private Date createTime;         // 创建时间
}
package com.medical.blood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("sample_status") // 对应样本状态跟踪表
public class SampleStatus {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long sampleId; // 关联样本ID
    private String status; // 样本状态
    private Date separationTime; // 分离完成时间
    private String coldStorageLocation; // 冷藏位置
    private Date updateTime; // 状态更新时间
}
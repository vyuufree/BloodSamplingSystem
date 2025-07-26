package com.medical.blood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("blood_collection") // 对应采血记录表
public class BloodCollection {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId; // 关联用户ID
    private Long sampleId; // 样本ID（唯一）
    private Date collectionTime; // 采血时间
    private String deviceId; // 设备编号
    private Double bloodVolume; // 采血量
}
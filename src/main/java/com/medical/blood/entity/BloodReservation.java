package com.medical.blood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("blood_reservation")
public class BloodReservation {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    @TableField("reservation_time")
    private java.util.Date reservationTime;
    private String deviceId;
    private String status;
}
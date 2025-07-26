package com.medical.blood.service.imp;

import com.baomidou.mybatisplus.extension.service.IService;
import com.medical.blood.entity.BloodReservation;

public interface BloodReservationService extends IService<BloodReservation> {
    // 保存采血预约
    boolean saveBloodReservation(BloodReservation bloodReservation);
    // 根据用户ID查询预约列表
    java.util.List<BloodReservation> listBloodReservationByUserId(Long userId);
    // 检查预约时间是否冲突
    boolean checkReservationConflict(BloodReservation bloodReservation);
}
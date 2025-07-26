package com.medical.blood.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medical.blood.entity.PaymentOrder;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PaymentOrderMapper extends BaseMapper<PaymentOrder> {
}
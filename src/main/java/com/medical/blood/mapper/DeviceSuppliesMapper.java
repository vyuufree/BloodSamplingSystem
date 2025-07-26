package com.medical.blood.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medical.blood.entity.DeviceSupplies;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DeviceSuppliesMapper extends BaseMapper<DeviceSupplies> {
    // 继承 BaseMapper，默认支持 CRUD 操作
}
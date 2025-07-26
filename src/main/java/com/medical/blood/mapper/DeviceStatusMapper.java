package com.medical.blood.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medical.blood.entity.DeviceStatus;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DeviceStatusMapper extends BaseMapper<DeviceStatus> {
    // 继承 BaseMapper，默认支持 CRUD 操作
}
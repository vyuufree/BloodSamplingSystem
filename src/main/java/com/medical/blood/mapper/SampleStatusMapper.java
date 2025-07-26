package com.medical.blood.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medical.blood.entity.SampleStatus;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SampleStatusMapper extends BaseMapper<SampleStatus> {
    // 支持状态更新、查询等操作
}
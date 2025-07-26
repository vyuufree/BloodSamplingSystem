package com.medical.blood.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medical.blood.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OperationLogMapper extends BaseMapper<OperationLog> {
}
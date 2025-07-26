package com.medical.blood.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("operation_log")
public class OperationLog {
    @TableId(type = IdType.AUTO)
    private Long id;
    // 操作人类型（1-普通用户，2-管理员）
    private Integer operatorType;
    // 操作人ID（关联用户表）
    private Long operatorId;
    // 操作类型（如"login", "appointment", "query_result"等）
    private String operationType;
    // 操作内容描述
    private String operationContent;
    // 操作IP地址
    private String operationIp;
    // 操作时间
    private Date operationTime;
}

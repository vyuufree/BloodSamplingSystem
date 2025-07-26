package com.medical.blood.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("message_log")
public class MessageLog {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Integer isAdmin;
    private String messageType;
    private String templateId;
    private String content;
    private Date sendTime;
    private String sendStatus;
    private String openid;
}

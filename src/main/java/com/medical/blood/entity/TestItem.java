package com.medical.blood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("test_item")
public class TestItem {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String itemName;
    private String category;
    @TableField("description")
    private String description;
}
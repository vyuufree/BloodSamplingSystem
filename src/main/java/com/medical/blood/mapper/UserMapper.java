package com.medical.blood.mapper; // 补充包声明

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.medical.blood.entity.User; // 补充正确的 User 类导入

public interface UserMapper extends BaseMapper<User> {
    // 若有自定义 SQL，可在此写抽象方法
}
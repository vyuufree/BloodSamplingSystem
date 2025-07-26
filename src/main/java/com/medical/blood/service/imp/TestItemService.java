package com.medical.blood.service.imp;

import com.baomidou.mybatisplus.extension.service.IService;
import com.medical.blood.entity.TestItem;

public interface TestItemService extends IService<TestItem> {
    // 新增检测项目
    boolean saveTestItem(TestItem testItem);
    // 编辑检测项目
    boolean updateTestItem(TestItem testItem);
    // 根据分类查询检测项目列表
    java.util.List<TestItem> listTestItemByCategory(String category);
}
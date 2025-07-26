# 血液采样系统

这是一个基于Spring Boot的血液采样管理系统，旨在提供血液采样预约、设备监控、样本追踪、支付订单、数据分析等功能。

## 功能特性

- **采样预约管理**：用户可以进行血液采样预约，并查看预约记录。
- **设备监控**：实时上传设备状态和耗材信息，监控设备运行状况。
- **样本追踪**：记录样本采集、处理和存储状态，提供样本详情查询。
- **支付订单**：集成微信支付，支持创建订单和处理支付回调。
- **检测项目管理**：管理检测项目信息，支持增删改查操作。
- **检测结果管理**：上传检测结果并更新样本状态。
- **用户管理**：支持用户登录和信息更新。
- **操作日志**：记录用户操作日志，便于审计和追踪。
- **数据分析**：提供设备使用统计、检测项目分布、采样效率分析等功能。
- **消息推送**：通过微信小程序推送检测结果通知、设备故障预警和预约成功通知。

## 模块结构

- **Controller**：处理HTTP请求，提供RESTful API接口。
- **Service**：业务逻辑层，处理具体业务操作。
- **Mapper**：数据访问层，与数据库交互。
- **Entity**：实体类，对应数据库表结构。
- **DTO**：数据传输对象，用于封装业务数据。
- **Util**：工具类，提供公共方法。
- **Config**：配置类，包括微信配置、支付配置等。

## 技术栈

- Spring Boot
- MyBatis Plus
- MySQL
- Redis
- 微信小程序
- 微信支付
- AOP（操作日志记录）

## 安装与部署

1. 克隆仓库：
   ```bash
   git clone https://gitee.com/vyuufree/blood-sampling-system.git
   ```

2. 导入数据库表结构（请根据实际数据库脚本导入）。

3. 修改配置文件 `application.yml` 或 `application.properties` 中的数据库连接信息、微信配置、支付配置等。

4. 构建项目：
   ```bash
   mvn clean package
   ```

5. 运行项目：
   ```bash
   java -jar blood-sampling-system.jar
   ```

## 使用说明

- **预约采样**：通过 `/bloodReservation/save` 接口提交预约信息。
- **设备状态上传**：通过 `/device/status/upload` 接口上传设备状态。
- **样本采集**：通过 `/sample/collect` 接口记录样本采集信息。
- **创建订单**：通过 `/order/create` 接口创建支付订单。
- **检测项目管理**：通过 `/testItem/save` 和 `/testItem/update` 接口管理检测项目。
- **检测结果上传**：通过 `/test-result/upload` 接口上传检测结果。
- **用户登录**：通过 `/userLogin/login` 接口进行用户登录。
- **数据分析**：通过 `/analysis/operation` 和 `/analysis/sample` 接口获取运营统计和样本分析数据。

## 贡献指南

欢迎贡献代码！请遵循以下步骤：

1. Fork 仓库。
2. 创建新分支。
3. 提交代码更改。
4. 发起 Pull Request。

## 许可证

本项目采用 MIT 许可证。详情请查看 [LICENSE](LICENSE) 文件。
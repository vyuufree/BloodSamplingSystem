# BloodSamplingSystem 项目文档

## 项目概述
BloodSamplingSystem 是一个基于互联网背景下的精准采血分离血清一体化设备的 Java 后端项目，
为采血检测相关业务提供支持，涵盖了用户管理、检测项目管理、样本状态跟踪、支付订单处理、消息推送等功能。

## 技术栈
### 主要框架
- **Spring Boot**：版本 3.4.8，用于快速搭建项目，简化开发流程。
- **MyBatis**：作为持久层框架，方便进行数据库操作。
- **Spring Security**：用于项目的安全认证和授权。

### 数据库
- **MySQL**：用于存储项目的各类数据，如用户信息、检测项目、检测结果等。
- **Redis**：结合 Spring Session 实现会话管理，提高系统性能。

### 其他依赖
- **Lombok**：简化 Java 代码的编写，减少样板代码。
- **JWT**：用于实现用户认证和授权。
- **微信小程序 SDK**：支持与微信小程序的交互，如用户登录等。

## 项目结构
### 主要目录
```
BloodSamplingSystem/
├── HELP.md
├── .idea/
│   ├── workspace.xml
│   ├── dataSources/
│   │   └── ffe53053-91ca-411b-833d-7fda7398c723.xml
│   ├── misc.xml
│   ├── vcs.xml
│   ├── modules.xml
│   ├── encodings.xml
│   └── libraries/
│       └── ...
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── medical/
│   │   │           └── blood/
│   │   │               ├── controller/
│   │   │               │   └── TestItemController.java
│   │   │               └── mapper/
│   │   │                   └── UserMapper.java
│   │   └── resources/
│   │       └── mapper/
│   └── test/
├── .gitignore
├── pom.xml
```

### 数据库表结构
- **user**：用户信息表，存储用户的基本信息，如姓名、身份证号、微信小程序 openid 等。
- **test_item**：检测项目表，记录检测项目的名称、分类、描述等信息。
- **test_result**：检测结果表，与用户表和采血记录表关联，存储检测结果。
- **message_log**：消息推送记录表，用于记录系统发送的消息通知。
- **operation_log**：系统操作日志表，记录用户的操作行为。
- **payment_order**：支付订单表，处理订单生成与支付联动。
- **sample_status**：样本状态跟踪表，跟踪样本的状态变化。

## 快速开始
### 环境准备
- **JDK**：版本 17
- **Maven**：版本 3.6.1
- **MySQL**：确保数据库服务正常运行
- **Redis**：确保 Redis 服务正常运行

### 配置项目
1. 打开 `pom.xml` 文件，确保依赖项正确配置。
2. 配置数据库连接信息，在 `application.properties` 或 `application.yml` 中添加以下内容：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blood_sampling_system
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```
3. 配置 Redis 连接信息：
```properties
spring.redis.host=localhost
spring.redis.port=6379
```

### 启动项目
1. 使用 Maven 进行项目构建：
```sh
mvn clean install
```
2. 启动 Spring Boot 应用程序：
```sh
mvn spring-boot:run
```

### 参考文档
- [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.4.8/maven-plugin)
- [MyBatis Quick Start](https://github.com/mybatis/spring-boot-starter/wiki/Quick-Start)
- [Accessing data with MySQL](https://spring.io/guides/gs/accessing-data-mysql/)
- [Securing a Web Application](https://spring.io/guides/gs/securing-web/)
- [Spring Boot and OAuth2](https://spring.io/guides/tutorials/spring-boot-oauth2/)
- [Authenticating a User with LDAP](https://spring.io/guides/gs/authenticating-ldap/)
- [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
- [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
- [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)

## 接口示例
### 分页查询检测项目列表
```java
// 分页查询检测项目列表
@GetMapping("/page")
public Page<TestItem> page(int pageNum, int pageSize) {
    Page<TestItem> page = new Page<>(pageNum, pageSize);
    LambdaQueryWrapper<TestItem> wrapper = new LambdaQueryWrapper<>();
    return testItemService.page(page, wrapper);
}
```

## 注意事项
- 由于 Maven 的设计，项目 POM 中包含了一些空的覆盖元素，以防止从父 POM 继承不需要的元素（如 `<license>` 和 `<developers>`）。如果手动切换到不同的父 POM 并希望继承这些元素，需要移除这些覆盖。
- 项目中使用了一些第三方库，确保网络环境可以正常下载这些依赖项。

## 贡献
欢迎对本项目进行贡献，如发现问题或有新的功能需求，请提交 issue 或 pull request。
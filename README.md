# 票务购票平台

基于 Spring Boot 3 + Vue 3 + MySQL 8 + MyBatis 3 的前后端分离项目

## 技术栈

### 后端
- Spring Boot 3.2.0
- MyBatis 3.0.3
- MySQL 8.0.33
- Java 17

### 前端
- Vue 3
- Vite

## 项目结构

```
ticket_platform/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/piaowutong/
│   │   │       ├── TicketPlatformApplication.java  # 启动类
│   │   │       ├── config/                          # 配置类
│   │   │       ├── common/                          # 通用类（Result、异常处理）
│   │   │       ├── controller/                      # 控制器
│   │   │       ├── service/                         # 服务层
│   │   │       ├── mapper/                          # MyBatis Mapper
│   │   │       ├── entity/                          # 实体类
│   │   │       └── dto/                             # 数据传输对象
│   │   └── resources/
│   │       ├── application.yml                      # 配置文件
│   │       ├── mapper/                              # MyBatis XML映射文件
│   │       └── db/                                  # 数据库脚本
│   └── test/
└── pom.xml
```

## 数据库配置

1. 创建数据库：
   ```sql
   CREATE DATABASE ticket_platform DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. 执行初始化脚本：
   - `src/main/resources/db/schema.sql` - 创建表结构
   - `src/main/resources/db/data.sql` - 初始化数据

3. 修改 `application.yml` 中的数据库连接信息：
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/ticket_platform?...
       username: root
       password: root
   ```

## 运行项目

1. 确保已安装：
   - JDK 17+
   - Maven 3.6+
   - MySQL 8.0+

2. 执行数据库脚本

3. 运行后端：
   ```bash
   mvn spring-boot:run
   ```
   或直接运行 `TicketPlatformApplication.java`

4. 后端服务地址：`http://localhost:8080/api`

## 模块进度

### 后端模块
- ✅ 模块1: 项目基础框架
- ⏳ 模块2: 用户模块（注册、登录、头像上传）
- ⏳ 模块3: 票务模块
- ⏳ 模块4: 想看模块
- ⏳ 模块5: 订单模块
- ⏳ 模块6: 观演人模块
- ⏳ 模块7: 地址模块
- ⏳ 模块8: 全局异常、统一响应

### 前端模块
- ⏳ 待开始




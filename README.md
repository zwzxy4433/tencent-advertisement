# Tencent Advertisement Reporting Demo

Java Spring Boot 示范工程，展示广告投放场景下的 MySQL 表结构设计、统计查询 SQL，以及对应的后端接口实现。

## 功能概述
- 定义广告账户、每日投放指标、用户注册、用户订单的数据库结构与示例数据。
- 提供查询接口：
  - 近 30 天各账户每日费用、点击率、注册率，以及注册率低于 10% 的账户费用占比。
  - 近 30 天每日广告费用与当天注册用户后续的下单情况（订单金额/次数/人数）。
- 支持应用启动时自动建表并初始化示例数据。
- 附带 `docker-compose.yml`，可一键拉起 MySQL 实例。

## 环境要求
- Java 17+
- Maven 3.9+
- Docker & Docker Compose（可选，用于快速启动 MySQL）

## 快速开始

### 1. 启动 MySQL（可选）
```bash
docker-compose up -d
```
容器会在首次启动时自动执行 `src/main/resources/sql/schema.sql` 与 `data.sql`，完成建表和示例数据导入。

### 2. 配置数据库连接
在 `src/main/resources/application.properties` 中确认数据库连接信息（默认端口 3306，数据库 `tencent_advertisement`）。

### 3. 编译运行
```bash
./mvnw spring-boot:run
```
或打包后运行：
```bash
./mvnw clean package
java -jar target/tencent-advertisement-0.0.1-SNAPSHOT.jar
```

服务默认监听 `http://localhost:8082`。

## API
基础路径：`/api/reports`

### GET `/api/reports/account-daily-performance`
- **说明**：返回近 30 天内每个账户的每日费用、曝光、点击、注册与相关比率，同时附带当日注册率低于 10% 的账户费用占比。

### GET `/api/reports/cost-order-details`
- **说明**：返回近 30 天每日广告花费，以及当天注册的用户在之后各日的下单统计。

## SQL 脚本
- `src/main/resources/sql/schema.sql`：建表脚本（附注释）。
- `src/main/resources/sql/data.sql`：示例数据。

## 目录结构
```
src/
 ├─ main/
 │   ├─ java/com/zwz/tencentadvertisement/
 │   │   ├─ controller/AdReportController.java
 │   │   ├─ service/AdReportService.java
 │   │   ├─ mapper/AdReportMapper.java
 │   │   └─ domain/{entity,dto}/...
 │   └─ resources/
 │       ├─ mapper/AdReportMapper.xml
 │       ├─ sql/{schema.sql,data.sql}
 │       └─ application.properties
 └─ test/

docker-compose.yml
README.md
pom.xml
```



# ib_myself - 公交管理系统

## 项目简介
基于 Java Swing 和 MySQL 的公交管理系统，支持管理员、调度员和司机三种角色的操作。

## 技术栈
- Java 8+
- Java Swing (GUI)
- MySQL 8.0
- JDBC

## 功能模块
- 用户管理（管理员/调度员/司机）
- 车辆管理
- 线路管理
- 站点管理
- 排班管理

## 运行环境
1. 安装 JDK 8 或更高版本
2. 安装 MySQL 8.0，创建数据库 `ib_myself`
3. 导入数据库脚本 `ib_myself.sql`

## 默认账号
- 管理员：张三 / 030527
- 调度员：李四 / 123456
- 司机：王五 / 123456

## 编译运行
```bash
# 编译
javac -cp lib/mysql-connector-java-8.0.29.jar -d out src/**/*.java

# 运行
java -cp out;lib/mysql-connector-java-8.0.29.jar main.Login
```
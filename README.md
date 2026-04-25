# 后端学习记录

> **最后更新时间**: 2026-04-19 02:38:45  
> **技术栈**: Spring Boot + MyBatis Plus + JWT + MySQL

---

## 📚 项目简介

这是一个个人学习后端的记录项目，用于记录学习过程中的时间节点、实现的功能模块以及技术积累。通过这个项目，可以清晰地追踪学习进度，并作为后续学习和回顾的参考。

---

## 📅 学习进度时间线

### 2026-04-19 (当前)

#### ✅ 已实现功能

| 模块 | 功能描述 | 状态 |
|------|----------|------|
| **基础框架** | Spring Boot 项目搭建 | ✅ 完成 |
| **数据库整合** | MyBatis Plus 配置与使用 | ✅ 完成 |
| **用户认证** | JWT 令牌生成与验证 | ✅ 完成 |
| **登录功能** | 用户登录接口实现 | ✅ 完成 |
| **用户管理** | 用户增删改查接口 | ✅ 完成 |
| **学生管理** | 学生信息增删改查接口 | ✅ 完成 |
| **统一响应** | Result 统一返回结果封装 | ✅ 完成 |
| **全局异常处理** | GlobalExceptionHandler 异常捕获 | ✅ 完成 |
| **拦截器** | JwtInterceptor 请求拦截 | ✅ 完成 |
| **跨域配置** | WebConfig 跨域支持 | ✅ 完成 |

#### 📁 项目结构

```
src/
├── main/
│   ├── java/com/example/
│   │   ├── App.java / Application.java    # 启动类
│   │   ├── controller/                    # 控制器层
│   │   │   ├── AuthController.java        # 认证相关接口
│   │   │   ├── UserController.java        # 用户管理接口
│   │   │   ├── StudentController.java     # 学生管理接口
│   │   │   └── HelloController.java       # 测试接口
│   │   ├── service/                       # 服务层
│   │   │   ├── UserService.java
│   │   │   └── StudentService.java
│   │   ├── mapper/                        # 数据访问层
│   │   │   ├── UserMapper.java
│   │   │   └── StudentMapper.java
│   │   ├── entity/                        # 实体类
│   │   │   ├── User.java
│   │   │   └── Student.java
│   │   ├── dto/                           # 数据传输对象
│   │   │   ├── LoginRequest.java
│   │   │   └── LoginResponse.java
│   │   ├── common/                        # 公共组件
│   │   │   └── Result.java                # 统一响应封装
│   │   ├── config/                        # 配置类
│   │   │   ├── MybatisPlusConfig.java     # MyBatis Plus 配置
│   │   │   └── WebConfig.java             # Web 配置(跨域等)
│   │   ├── interceptor/                   # 拦截器
│   │   │   └── JwtInterceptor.java        # JWT 拦截器
│   │   ├── exception/                     # 异常处理
│   │   │   └── GlobalExceptionHandler.java
│   │   └── util/                          # 工具类
│   │       └── JwtUtil.java               # JWT 工具
│   └── resources/                         # 配置文件
└── test/                                  # 测试代码
```

#### 🔧 核心技术点

- **Spring Boot**: 快速构建 RESTful API
- **MyBatis Plus**: 简化数据库操作，提供 CRUD 封装
- **JWT**: 无状态认证，实现用户登录验证
- **统一响应格式**: `Result<T>` 封装成功/失败响应
- **全局异常处理**: 统一捕获并处理系统异常
- **拦截器机制**: 对请求进行权限校验

---

## 🎯 后续学习计划

- [ ] 添加角色权限管理 (RBAC)
- [ ] 集成 Redis 缓存
- [ ] 实现文件上传功能
- [ ] 添加日志记录 (AOP)
- [ ] 单元测试覆盖
- [ ] Docker 容器化部署
- [ ] API 文档 (Swagger/Knife4j)

---

## 📝 使用说明

### 启动项目

```bash
# 确保已安装 JDK 1.8+ 和 Maven
mvn spring-boot:run
```

### 配置数据库

在 `application.yml` 或 `application.properties` 中配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/your_database
    username: your_username
    password: your_password
```

### 测试接口

- 登录接口：`POST /api/auth/login`
- 用户列表：`GET /api/users` (需携带 JWT 令牌)
- 学生管理：`GET/POST/PUT/DELETE /api/students` (需携带 JWT 令牌)

---

## 📖 学习笔记

详细的学习笔记请查看：[SpringBoot 项目搭建笔记.md](./SpringBoot 项目搭建笔记.md)

---

## 📌 备注

本项目将持续更新，每次新增功能或学习新技术时，将在此 README 中记录时间节点和实现内容，便于追踪学习进度。

**创建日期**: 2026-04-19  
**作者**: 个人学习记录

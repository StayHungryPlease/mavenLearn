# Spring Boot 项目搭建笔记

> 本笔记采用"索引式"记录，记住"是什么、为什么、去哪查"，细节交给 IDE 和 AI。

---

## 一、快速创建项目

### 方式 1：官网脚手架（推荐新手）
- 网址：https://start.spring.io/
- 选择依赖 → 下载 ZIP → 解压 → IDEA 打开

### 方式 2：IDEA 直接创建
```
File → New → Project → Spring Initializr
→ 选择 Spring Boot 版本
→ 勾选需要的依赖
→ Finish
```

### 方式 3：复制模板项目（推荐熟练后）
- 保存一个干净的模板项目
- 新项目直接复制
- 改名、改包名、改配置即可

---

## 二、项目结构（标准三层架构）

```
src/main/java/com/example/project/
├── ProjectApplication.java      ← 启动类（必须有 @SpringBootApplication）
├── controller/                  ← 控制层：接收请求、返回响应
│   └── XxxController.java
├── service/                     ← 业务层：处理业务逻辑
│   ├── XxxService.java          ← 接口（可选）
│   └── impl/
│       └── XxxServiceImpl.java  ← 实现类
├── mapper/                      ← 数据层：数据库操作（MyBatis-Plus）
│   └── XxxMapper.java
├── entity/                      ← 实体类：对应数据库表
│   └── Xxx.java
├── dto/                         ← 数据传输对象（可选）
│   └── XxxDTO.java
├── vo/                          ← 视图对象（可选）
│   └── XxxVO.java
├── common/                      ← 通用类
│   ├── Result.java              ← 统一返回结果
│   └── PageResult.java          ← 分页结果
├── config/                      ← 配置类
│   └── WebConfig.java
├── exception/                   ← 异常处理
│   ├── BusinessException.java   ← 自定义业务异常
│   └── GlobalExceptionHandler.java  ← 全局异常处理
└── utils/                       ← 工具类
    └── XxxUtil.java

src/main/resources/
├── application.yml              ← 主配置文件（推荐 yml 格式）
├── application-dev.yml          ← 开发环境配置
├── application-prod.yml         ← 生产环境配置
├── mapper/                      ← MyBatis XML 文件（如果用 XML 方式）
│   └── XxxMapper.xml
└── static/                      ← 静态资源
```

### 三层架构理解

| 层级 | 作用 | 关键词 |
|-----|------|-------|
| Controller | 接收请求、参数校验、调用 Service、返回结果 | @RestController, @RequestMapping |
| Service | 业务逻辑处理、事务控制 | @Service, @Transactional |
| Mapper | 数据库 CRUD 操作 | @Mapper, BaseMapper |

**为什么要分层？**
- 解耦：各层职责清晰
- 复用：Service 可以被多个 Controller 调用
- 维护：改一层不影响其他层

---

## 三、pom.xml 常用依赖

### 3.1 基础依赖模板

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <!-- 继承 Spring Boot 父项目 -->
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.3.0</version>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>my-project</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <properties>
        <java.version>21</java.version>
    </properties>

    <dependencies>
        <!-- 见下方依赖列表 -->
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

### 3.2 常用依赖速查表

| 功能 | 依赖 | 说明 |
|-----|------|-----|
| **Web 开发** | spring-boot-starter-web | REST API、Tomcat |
| **数据库操作** | mybatis-plus-spring-boot3-starter | MyBatis-Plus（推荐） |
| **MySQL 驱动** | mysql-connector-j | 连接 MySQL |
| **参数校验** | spring-boot-starter-validation | @Valid, @NotBlank 等 |
| **Lombok** | lombok | @Data, @Getter 等 |
| **Redis** | spring-boot-starter-data-redis | 缓存 |
| **JWT** | jjwt-api, jjwt-impl, jjwt-jackson | 登录认证 |
| **Swagger 文档** | springdoc-openapi-starter-webmvc-ui | API 文档 |
| **日志** | spring-boot-starter-logging | 默认包含，无需额外添加 |
| **测试** | spring-boot-starter-test | 单元测试 |

### 3.3 依赖版本速查

```xml
<!-- Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- MyBatis-Plus（注意 Spring Boot 3 用这个版本） -->
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-spring-boot3-starter</artifactId>
    <version>3.5.5</version>
</dependency>

<!-- MySQL -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- 参数校验 -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>

<!-- Lombok -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>

<!-- Redis -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>

<!-- Swagger API 文档 -->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.3.0</version>
</dependency>
```

---

## 四、配置文件 application.yml

### 4.1 完整配置模板

```yaml
# 服务器配置
server:
  port: 8080

# Spring 配置
spring:
  application:
    name: my-project
  
  # 数据源配置
  datasource:
    url: jdbc:mysql://localhost:3306/my_db?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8
    username: root
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver
    # HikariCP 连接池配置
    hikari:
      minimum-idle: 5
      maximum-pool-size: 20
      idle-timeout: 30000
      max-lifetime: 1800000
      connection-timeout: 30000
  
  # Redis 配置
  data:
    redis:
      host: localhost
      port: 6379
      password: 
      database: 0
      timeout: 3000

# MyBatis-Plus 配置
mybatis-plus:
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # 打印 SQL
    map-underscore-to-camel-case: true  # 下划线转驼峰
  global-config:
    db-config:
      id-type: auto  # 主键自增
      logic-delete-field: deleted  # 逻辑删除字段
      logic-delete-value: 1
      logic-not-delete-value: 0
  mapper-locations: classpath:mapper/*.xml  # XML 文件位置

# 日志配置
logging:
  level:
    com.example: debug
    org.springframework: info
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
```

### 4.2 多环境配置

```yaml
# application.yml（主配置）
spring:
  profiles:
    active: dev  # 激活开发环境

# application-dev.yml（开发环境）
server:
  port: 8080
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dev_db

# application-prod.yml（生产环境）
server:
  port: 80
spring:
  datasource:
    url: jdbc:mysql://prod-server:3306/prod_db
```

---

## 五、常用注解速查

### 5.1 Controller 层

| 注解 | 作用 | 示例 |
|-----|------|-----|
| @RestController | 标记为 REST 控制器 | 类上 |
| @RequestMapping | 定义基础路径 | @RequestMapping("/users") |
| @GetMapping | GET 请求 | @GetMapping("/{id}") |
| @PostMapping | POST 请求 | @PostMapping |
| @PutMapping | PUT 请求 | @PutMapping |
| @DeleteMapping | DELETE 请求 | @DeleteMapping("/{id}") |
| @PathVariable | 获取路径参数 | @PathVariable Long id |
| @RequestParam | 获取查询参数 | @RequestParam String name |
| @RequestBody | 获取请求体 JSON | @RequestBody User user |
| @Valid | 开启参数校验 | @RequestBody @Valid User user |

### 5.2 Service 层

| 注解 | 作用 | 示例 |
|-----|------|-----|
| @Service | 标记为服务类 | 类上 |
| @Transactional | 开启事务 | 方法或类上 |
| @Autowired | 依赖注入 | @Autowired private UserMapper userMapper; |

### 5.3 Mapper 层

| 注解 | 作用 | 示例 |
|-----|------|-----|
| @Mapper | 标记为 Mapper 接口 | 接口上 |

### 5.4 Entity 层

| 注解 | 作用 | 示例 |
|-----|------|-----|
| @Data | Lombok：生成 getter/setter/toString 等 | 类上 |
| @TableName | 指定表名 | @TableName("t_user") |
| @TableId | 指定主键 | @TableId(type = IdType.AUTO) |
| @TableField | 指定字段名 | @TableField("user_name") |
| @TableLogic | 逻辑删除 | 字段上 |

### 5.5 参数校验注解

| 注解 | 作用 | 示例 |
|-----|------|-----|
| @NotNull | 不能为 null | @NotNull(message = "不能为空") |
| @NotBlank | 不能为空字符串 | @NotBlank(message = "用户名不能为空") |
| @Size | 字符串长度范围 | @Size(min = 2, max = 20) |
| @Min | 最小值 | @Min(value = 0) |
| @Max | 最大值 | @Max(value = 150) |
| @Email | 邮箱格式 | @Email(message = "邮箱格式不正确") |
| @Pattern | 正则匹配 | @Pattern(regexp = "^1[3-9]\\d{9}$") |

---

## 六、代码模板

### 6.1 Entity 实体类模板

```java
package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("t_user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String username;
    private String password;
    private String email;
    private Integer age;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    @TableLogic
    private Integer deleted;
}
```

### 6.2 Mapper 接口模板

```java
package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // BaseMapper 已提供：insert, update, delete, select 等方法
    // 如需自定义 SQL，可在这里定义方法，配合 XML 或 @Select 注解
}
```

### 6.3 Service 类模板

```java
package com.example.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService extends ServiceImpl<UserMapper, User> {

    // 查询所有
    public List<User> findAll() {
        return this.list();
    }

    // 根据 ID 查询
    public User findById(Long id) {
        return this.getById(id);
    }

    // 条件查询
    public List<User> findByAgeGreaterThan(Integer age) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.gt("age", age);
        return this.list(wrapper);
    }

    // 新增
    @Transactional
    public boolean addUser(User user) {
        return this.save(user);
    }

    // 更新
    @Transactional
    public boolean updateUser(User user) {
        return this.updateById(user);
    }

    // 删除
    @Transactional
    public boolean deleteUser(Long id) {
        return this.removeById(id);
    }
}
```

### 6.4 Controller 类模板

```java
package com.example.controller;

import com.example.common.Result;
import com.example.entity.User;
import com.example.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public Result<List<User>> list() {
        return Result.success(userService.findAll());
    }

    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    @PostMapping
    public Result<String> add(@Valid @RequestBody User user) {
        boolean success = userService.addUser(user);
        return success ? Result.success("新增成功") : Result.error("新增失败");
    }

    @PutMapping
    public Result<String> update(@Valid @RequestBody User user) {
        boolean success = userService.updateUser(user);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = userService.deleteUser(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
}
```

### 6.5 统一返回结果类

```java
package com.example.common;

import lombok.Data;

@Data
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("成功");
        return result;
    }

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("成功");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success(String msg, T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
}
```

### 6.6 全局异常处理类

```java
package com.example.exception;

import com.example.common.Result;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        return Result.error(400, message);
    }

    @ExceptionHandler(BindException.class)
    public Result<Void> handleBindException(BindException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        return Result.error(400, message);
    }

    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        return Result.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        e.printStackTrace();
        return Result.error("服务器内部错误");
    }
}
```

### 6.7 自定义业务异常类

```java
package com.example.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final Integer code;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
```

---

## 七、MyBatis-Plus 常用操作

### 7.1 QueryWrapper 条件构造

```java
QueryWrapper<User> wrapper = new QueryWrapper<>();

// 等于
wrapper.eq("username", "admin");        // username = 'admin'

// 不等于
wrapper.ne("status", 0);                 // status != 0

// 大于/小于
wrapper.gt("age", 18);                   // age > 18
wrapper.ge("age", 18);                   // age >= 18
wrapper.lt("age", 60);                   // age < 60
wrapper.le("age", 60);                   // age <= 60

// 范围
wrapper.between("age", 18, 60);          // age BETWEEN 18 AND 60

// 模糊查询
wrapper.like("username", "张");          // username LIKE '%张%'
wrapper.likeLeft("username", "张");      // username LIKE '%张'
wrapper.likeRight("username", "张");     // username LIKE '张%'

// IN 查询
wrapper.in("id", Arrays.asList(1, 2, 3)); // id IN (1, 2, 3)

// NULL 判断
wrapper.isNull("email");                 // email IS NULL
wrapper.isNotNull("email");              // email IS NOT NULL

// 排序
wrapper.orderByDesc("create_time");      // ORDER BY create_time DESC
wrapper.orderByAsc("id");                // ORDER BY id ASC

// 限制条数
wrapper.last("LIMIT 10");                // LIMIT 10

// 链式调用
wrapper.eq("status", 1)
       .like("username", "张")
       .orderByDesc("create_time");
```

### 7.2 LambdaQueryWrapper（推荐，避免硬编码字段名）

```java
LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(User::getUsername, "admin")
       .like(User::getEmail, "qq")
       .orderByDesc(User::getCreateTime);
```

### 7.3 分页查询

```java
// 1. 配置分页拦截器（MyBatis-Plus 3.4+ 需要配置）
@Configuration
public class MybatisPlusConfig {
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}

// 2. 使用分页
public IPage<User> findByPage(int page, int size) {
    Page<User> pageParam = new Page<>(page, size);
    return this.page(pageParam);
}

// 3. 带条件的分页
public IPage<User> findByPage(int page, int size, String username) {
    Page<User> pageParam = new Page<>(page, size);
    LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
    wrapper.like(StringUtils.hasText(username), User::getUsername, username);
    return this.page(pageParam, wrapper);
}
```

---

## 八、常见问题排查

### 8.1 启动问题

| 问题 | 原因 | 解决方案 |
|-----|------|---------|
| 端口被占用 | 8080 已被其他程序使用 | 改 server.port 或关闭占用程序 |
| 数据库连接失败 | url/username/password 错误 | 检查配置文件 |
| Bean 创建失败 | 缺少依赖或注解 | 检查 @MapperScan、@ComponentScan |
| 找不到 Mapper | 未扫描到 Mapper | 在启动类加 @MapperScan("com.example.mapper") |

### 8.2 运行时问题

| 问题 | 原因 | 解决方案 |
|-----|------|---------|
| SQL 执行慢 | 缺少索引 | 添加索引，用 EXPLAIN 分析 |
| 中文乱码 | 编码问题 | 数据库和连接都设置 utf8mb4 |
| 事务不生效 | 方法非 public 或异常被捕获 | 检查事务配置 |
| 参数校验不生效 | 缺少 @Valid | 在参数前加 @Valid |

### 8.3 调试技巧

```yaml
# 开启 SQL 日志
mybatis-plus:
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl

# 开启详细日志
logging:
  level:
    com.example: debug
```

---

## 九、性能优化要点

### 9.1 数据库层面

| 优化点 | 说明 |
|-------|------|
| 索引 | 为常用查询字段添加索引 |
| 避免 SELECT * | 只查询需要的字段 |
| 分页查询 | 避免一次性加载大量数据 |
| 连接池 | 配置 HikariCP 连接池参数 |

### 9.2 应用层面

| 优化点 | 说明 |
|-------|------|
| 缓存 | Redis 缓存热点数据 |
| 异步 | 复杂操作使用 @Async 异步处理 |
| 批量操作 | 批量插入/更新减少数据库交互 |
| 连接复用 | 数据库连接池配置 |

---

## 十、常用工具网站

| 用途 | 网址 |
|-----|------|
| Spring Boot 脚手架 | https://start.spring.io/ |
| Maven 中央仓库 | https://mvnrepository.com/ |
| MyBatis-Plus 文档 | https://baomidou.com/ |
| Spring Boot 文档 | https://spring.io/projects/spring-boot |
| 正则表达式测试 | https://regex101.com/ |
| JSON 格式化 | https://www.json.cn/ |

---

## 十一、学习路径建议

```
第 1 阶段：基础搭建
├── 会创建 Spring Boot 项目
├── 理解三层架构
├── 会用 MyBatis-Plus 做 CRUD
└── 会写 REST API

第 2 阶段：进阶功能
├── 参数校验
├── 统一返回结果
├── 全局异常处理
├── 分页查询
└── 多环境配置

第 3 阶段：性能优化
├── 数据库索引优化
├── Redis 缓存
├── 连接池配置
└── SQL 优化

第 4 阶段：项目实战
├── 完整的业务模块开发
├── 登录认证（JWT）
├── 接口文档（Swagger）
└── 单元测试
```

---

> **记住**：这份笔记是用来"查"的，不是用来"背"的。多动手实践，遇到问题回来查阅即可。

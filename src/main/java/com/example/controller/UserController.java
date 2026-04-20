package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.annotation.Log;
import com.example.common.Result;
import com.example.entity.User;
import com.example.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "用户管理", description = "用户增删改查接口")
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Log(module = "用户管理", operation = "查询所有用户")
    @Operation(summary = "获取所有用户")
    @GetMapping
    public Result<List<User>> getAllUsers() {
        List<User> users = userService.findAll();
        return Result.success(users);
    }

    @Log(module = "用户管理", operation = "分页查询用户")
    @Operation(summary = "分页查询用户")
    @GetMapping("/page")
    public Result<Page<User>> getUsersByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<User> page = userService.findByPage(pageNum, pageSize);
        return Result.success(page);
    }

    @Log(module = "用户管理", operation = "根据ID查询用户")
    @Operation(summary = "根据ID查询用户")
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    @Log(module = "用户管理", operation = "查询年龄大于指定值的用户")
    @Operation(summary = "查询年龄大于指定值的用户")
    @GetMapping("/age/gt/{age}")
    public Result<List<User>> getUsersByAgeGreaterThan(@PathVariable Integer age) {
        List<User> users = userService.findByAgeGreaterThan(age);
        return Result.success(users);
    }

    @Log(module = "用户管理", operation = "查询年龄小于指定值的用户")
    @Operation(summary = "查询年龄小于指定值的用户")
    @GetMapping("/age/lt/{age}")
    public Result<List<User>> getUsersByAgeLessThan(@PathVariable Integer age) {
        List<User> users = userService.findByAgeLessThan(age);
        return Result.success(users);
    }

    @Log(module = "用户管理", operation = "查询年龄区间内的用户")
    @Operation(summary = "查询年龄区间内的用户")
    @GetMapping("/age/between")
    public Result<List<User>> getUsersByAgeBetween(
            @RequestParam Integer minAge,
            @RequestParam Integer maxAge) {
        List<User> users = userService.findByAgeBetween(minAge, maxAge);
        return Result.success(users);
    }

    @Log(module = "用户管理", operation = "新增用户")
    @Operation(summary = "新增用户")
    @PostMapping
    public Result<String> addUser(@Valid @RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        boolean success = userService.addUser(user);
        return success ? Result.success("新增成功") : Result.error("新增失败");
    }

    @Log(module = "用户管理", operation = "更新用户")
    @Operation(summary = "更新用户")
    @PutMapping
    public Result<String> updateUser(@Valid @RequestBody User user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        boolean success = userService.updateUser(user);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }

    @Log(module = "用户管理", operation = "删除用户")
    @Operation(summary = "删除用户")
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable Long id) {
        boolean success = userService.deleteUser(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
}

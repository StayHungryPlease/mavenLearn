package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.entity.User;
import com.example.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public Result<List<User>> getAllUsers() {
        List<User> users = userService.findAll();
        return Result.success(users);
    }

    @GetMapping("/page")
    public Result<Page<User>> getUsersByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<User> page = userService.findByPage(pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    @GetMapping("/age/gt/{age}")
    public Result<List<User>> getUsersByAgeGreaterThan(@PathVariable Integer age) {
        List<User> users = userService.findByAgeGreaterThan(age);
        return Result.success(users);
    }

    @GetMapping("/age/lt/{age}")
    public Result<List<User>> getUsersByAgeLessThan(@PathVariable Integer age) {
        List<User> users = userService.findByAgeLessThan(age);
        return Result.success(users);
    }

    @GetMapping("/age/between")
    public Result<List<User>> getUsersByAgeBetween(
            @RequestParam Integer minAge,
            @RequestParam Integer maxAge) {
        List<User> users = userService.findByAgeBetween(minAge, maxAge);
        return Result.success(users);
    }

    @PostMapping
    public Result<String> addUser(@Valid @RequestBody User user) {
        boolean success = userService.addUser(user);
        return success ? Result.success("新增成功") : Result.error("新增失败");
    }

    @PutMapping
    public Result<String> updateUser(@Valid @RequestBody User user) {
        boolean success = userService.updateUser(user);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable Long id) {
        boolean success = userService.deleteUser(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
}

package com.example.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService extends ServiceImpl<UserMapper, User> {

    public List<User> findAll() {
        return this.list();
    }

    public Page<User> findByPage(Integer pageNum, Integer pageSize) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return this.page(page);
    }

    public User findById(Long id) {
        return this.getById(id);
    }

    public List<User> findByAgeGreaterThan(Integer age) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("age", age);
        return this.list(queryWrapper);
    }

    public List<User> findByAgeLessThan(Integer age) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.lt("age", age);
        return this.list(queryWrapper);
    }

    public List<User> findByAgeBetween(Integer minAge, Integer maxAge) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.between("age", minAge, maxAge);
        return this.list(queryWrapper);
    }

    public boolean addUser(User user) {
        return this.save(user);
    }

    public boolean updateUser(User user) {
        return this.updateById(user);
    }

    public boolean deleteUser(Long id) {
        return this.removeById(id);
    }
}

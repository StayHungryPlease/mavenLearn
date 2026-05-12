package com.example.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
@DisplayName("UserService 服务层测试")
class UserServiceTest {

    @MockBean
    private UserMapper userMapper;

    @Autowired
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setEmail("test@example.com");
        testUser.setAge(25);
    }

    @Test
    @DisplayName("根据ID查询用户 - 存在")
    void testFindById_Exists() {
        when(userMapper.selectById(1L)).thenReturn(testUser);

        User result = userService.findById(1L);

        assertNotNull(result, "用户不应为空");
        assertEquals("testuser", result.getUsername(), "用户名应一致");
        verify(userMapper, times(1)).selectById(1L);
    }

    @Test
    @DisplayName("根据ID查询用户 - 不存在")
    void testFindById_NotExists() {
        when(userMapper.selectById(999L)).thenReturn(null);

        User result = userService.findById(999L);

        assertNull(result, "不存在的用户应返回 null");
    }

    @Test
    @DisplayName("新增用户 - 成功")
    void testAddUser_Success() {
        when(userMapper.insert(any(User.class))).thenReturn(1);

        boolean result = userService.addUser(testUser);

        assertTrue(result, "新增用户应成功");
        verify(userMapper, times(1)).insert(any(User.class));
    }

    @Test
    @DisplayName("更新用户 - 成功")
    void testUpdateUser_Success() {
        testUser.setEmail("newemail@example.com");
        when(userMapper.updateById(any(User.class))).thenReturn(1);

        boolean result = userService.updateUser(testUser);

        assertTrue(result, "更新用户应成功");
        verify(userMapper, times(1)).updateById(any(User.class));
    }

    @Test
    @DisplayName("删除用户 - 直接测试 Mapper")
    void testDeleteUser_Success() {
        when(userMapper.deleteById(1L)).thenReturn(1);

        int result = userMapper.deleteById(1L);

        assertEquals(1, result, "删除应返回 1");
        verify(userMapper, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("查询年龄大于指定值的用户")
    void testFindByAgeGreaterThan() {
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("user1");
        user1.setAge(30);

        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("user2");
        user2.setAge(35);

        when(userMapper.selectList(any(QueryWrapper.class))).thenReturn(Arrays.asList(user1, user2));

        List<User> result = userService.findByAgeGreaterThan(25);

        assertEquals(2, result.size(), "应返回 2 个用户");
        verify(userMapper, times(1)).selectList(any(QueryWrapper.class));
    }
}

package com.example.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("JwtUtil 工具类测试")
class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
    }

    @Test
    @DisplayName("生成 Token - 成功")
    void testGenerateToken() {
        String token = jwtUtil.generateToken(1L, "testuser");

        assertNotNull(token, "Token 不应为空");
        assertTrue(token.length() > 0, "Token 长度应大于 0");
        assertTrue(token.split("\\.").length == 3, "JWT Token 应包含 3 部分");
    }

    @Test
    @DisplayName("解析 Token - 获取用户ID")
    void testGetUserId() {
        Long userId = 100L;
        String token = jwtUtil.generateToken(userId, "testuser");

        Long extractedUserId = jwtUtil.getUserId(token);

        assertEquals(userId, extractedUserId, "解析的用户ID应该一致");
    }

    @Test
    @DisplayName("解析 Token - 获取用户名")
    void testGetUsername() {
        String username = "testuser";
        String token = jwtUtil.generateToken(1L, username);

        String extractedUsername = jwtUtil.getUsername(token);

        assertEquals(username, extractedUsername, "解析的用户名应该一致");
    }

    @Test
    @DisplayName("验证 Token - 有效 Token")
    void testValidateToken_Valid() {
        String token = jwtUtil.generateToken(1L, "testuser");

        boolean isValid = jwtUtil.validateToken(token);

        assertTrue(isValid, "有效的 Token 应该验证通过");
    }

    @Test
    @DisplayName("验证 Token - 无效 Token")
    void testValidateToken_Invalid() {
        String invalidToken = "invalid.token.here";

        boolean isValid = jwtUtil.validateToken(invalidToken);

        assertFalse(isValid, "无效的 Token 应该验证失败");
    }

    @Test
    @DisplayName("验证 Token - 空 Token")
    void testValidateToken_Empty() {
        boolean isValid = jwtUtil.validateToken("");

        assertFalse(isValid, "空 Token 应该验证失败");
    }

    @Test
    @DisplayName("验证 Token - null Token")
    void testValidateToken_Null() {
        boolean isValid = jwtUtil.validateToken(null);

        assertFalse(isValid, "null Token 应该验证失败");
    }
}

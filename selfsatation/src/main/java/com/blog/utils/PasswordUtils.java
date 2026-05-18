package com.blog.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码工具类
 * 
 * BCrypt 说明：
 * - BCrypt是一种单向加密算法
 * - 每次加密结果都不同（加盐）
 * - 安全性高，适合存储密码
 * - 无法解密，只能验证
 * 
 * 为什么使用BCrypt：
 * - 防止彩虹表攻击
 * - 防止暴力破解
 * - 即使数据库泄露，攻击者也无法破解密码
 * 
 * 使用场景：
 * - 用户注册：加密密码后存储
 * - 用户登录：验证密码是否正确
 * - 修改密码：加密新密码后存储
 * 
 * 开发流程：
 * 1. 用户注册时，使用encode方法加密密码
 * 2. 将加密后的密码存储到数据库
 * 3. 用户登录时，使用matches方法验证密码
 * 4. 验证成功后，允许登录
 * 
 * 安全注意事项：
 * - 永远不要存储明文密码
 * - 不要使用MD5、SHA1等弱加密算法
 * - 使用BCrypt等强加密算法
 * - 每次加密都自动加盐，提高安全性
 */
public class PasswordUtils {

    /**
     * BCrypt密码加密器
     * - 静态变量，全局共享
     * - 避免重复创建，提高性能
     */
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * 加密密码
     * 
     * @param rawPassword 明文密码
     * @return 加密后的密码
     * 
     * 工作流程：
     * 1. 接收明文密码
     * 2. 自动生成随机盐值
     * 3. 使用BCrypt算法加密
     * 4. 返回加密后的密码
     * 
     * 加密特点：
     * - 每次加密结果都不同
     * - 包含盐值和加密后的密码
     * - 格式：$2a$10$盐值加密后的密码
     * 
     * 加密示例：
     * - 明文：123456
     * - 第一次加密：$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
     * - 第二次加密：$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG
     * 
     * 使用场景：
     * - 用户注册：encode(user.getPassword())
     * - 修改密码：encode(newPassword)
     * 
     * 注意事项：
     * - 每次加密结果都不同，这是正常的
     * - 加密后的密码长度固定（60字符）
     * - 无法解密，只能验证
     */
    public static String encode(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    /**
     * 验证密码
     * 
     * @param rawPassword 明文密码
     * @param encodedPassword 加密后的密码
     * @return 密码是否匹配
     * 
     * 工作流程：
     * 1. 接收明文密码和加密后的密码
     * 2. 从加密后的密码中提取盐值
     * 3. 使用相同的盐值加密明文密码
     * 4. 对比加密结果
     * 5. 返回是否匹配
     * 
     * 验证特点：
     * - 即使加密结果不同，也能正确验证
     * - 使用相同的盐值加密
     * - 对比加密后的结果
     * 
     * 验证示例：
     * - 明文：123456
     * - 加密后的密码：$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
     * - 验证：matches("123456", "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy")
     * - 结果：true
     * 
     * 使用场景：
     * - 用户登录：matches(inputPassword, user.getPassword())
     * - 修改密码：matches(oldPassword, user.getPassword())
     * 
     * 注意事项：
     * - 明文密码和加密后的密码不能为null
     * - 加密后的密码必须是BCrypt格式
     * - 验证失败时返回false
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}
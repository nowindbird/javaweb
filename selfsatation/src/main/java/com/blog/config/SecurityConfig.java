package com.blog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security 安全配置类
 * 
 * @Configuration 注解说明：
 * - 表示这是一个配置类，相当于Spring的XML配置文件
 * - Spring会扫描这个类，并执行其中的@Bean方法（@bean方法是
 * 
 * @EnableWebSecurity 注解说明：
 * - 启用Spring Security安全框架
 * - 会自动配置安全相关的功能
 * 
 * Spring Security 作用：
 * - 用户认证（登录）
 * - 用户授权（权限控制）
 * - 密码加密
 * - 会话管理
 * - CSRF防护
 * 
 * 开发流程：
 * 1. 配置哪些URL需要认证，哪些不需要
 * 2. 配置登录页面和登录处理URL
 * 3. 配置密码加密方式
 * 4. 配置权限控制规则
 * 
 * 权限说明：
 * - ROLE_ADMIN: 管理员角色，可以访问后台
 * - ROLE_USER: 普通用户角色
 * - 未登录用户：只能访问公开页面
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * 配置密码加密器
     * 
     * @Bean 注解说明：
     * - 表示这个方法返回的对象会被Spring管理
     - Spring会在需要时自动注入这个Bean
     * 
     * BCryptPasswordEncoder 说明：
     * - BCrypt是一种单向加密算法
     * - 每次加密结果都不同（加盐）
     * - 安全性高，适合存储密码
     * 
     * 使用场景：
     * - 用户注册时：passwordEncoder.encode(明文密码) -> 加密后的密码
     * - 用户登录时：passwordEncoder.matches(明文密码, 加密后的密码) -> 是否匹配
     * 
     * 开发流程：
     * 1. 用户注册时，使用BCrypt加密密码
     * 2. 将加密后的密码存储到数据库
     * 3. 用户登录时，对比加密后的密码
     * 
     * 安全性：
     * - 即使数据库泄露，攻击者也无法破解密码
     * - 每次加密都自动加盐，防止彩虹表攻击
     * 
     * @return BCryptPasswordEncoder 密码加密器实例
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 配置认证管理器
     * 
     * AuthenticationManager 说明：
     * - 负责处理用户认证
     * - 在登录时，会调用这个管理器验证用户名和密码
     * 
     * 工作流程：
     * 1. 用户提交登录表单
     * 2. AuthenticationManager接收用户名和密码
     * 3. 调用UserDetailsService加载用户信息
     * 4. 验证密码是否正确
     * 5. 返回认证结果
     * 
     * @param config 认证配置对象
     * @return AuthenticationManager 认证管理器实例
     * @throws Exception 配置异常
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /**
     * 配置安全过滤器链
     * 
     * SecurityFilterChain 说明：
     * - 这是Spring Security的核心配置
     * - 定义了所有安全相关的规则
     * - 包括URL权限、登录、登出等
     * 
     * 配置说明：
     * 1. CSRF防护：禁用（前后端分离项目通常禁用）
     * 2. URL权限控制：定义哪些URL需要认证，哪些不需要
     * 3. 登录配置：自定义登录页面和登录处理URL
     * 4. 登出配置：自定义登出URL和成功后的跳转页面
     * 5. 异常处理：配置无权限时的跳转页面
     * 
     * 权限规则：
     * - /admin/**: 需要ADMIN角色
     * - /api/admin/**: 需要ADMIN角色
     * - /static/**, /css/**, /js/**等: 允许所有人访问
     * - /login: 允许所有人访问（登录页面）
     * - /comment/**: 允许所有人访问（评论功能）
     * - 其他URL: 允许所有人访问
     * 
     * @param http HttpSecurity配置对象
     * @return SecurityFilterChain 安全过滤器链
     * @throws Exception 配置异常
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 禁用CSRF防护
            // CSRF（跨站请求伪造）是一种攻击方式
            // 前后端分离的项目通常禁用CSRF，使用Token验证
            .csrf(csrf -> csrf.disable())
            
            // 配置URL权限控制
            .authorizeHttpRequests(auth -> auth
                // 后台管理页面需要ADMIN角色
                .requestMatchers("/admin/**").hasRole("ADMIN")
                // 后台API接口需要ADMIN角色
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                // 静态资源允许所有人访问
                .requestMatchers("/static/**", "/css/**", "/js/**", "/images/**", "/fonts/**", "/favicon.ico").permitAll()
                // 登录页面允许所有人访问
                .requestMatchers("/login").permitAll()
                // 评论功能允许所有人访问
                .requestMatchers("/comment/**").permitAll()
                // 其他URL允许所有人访问
                .anyRequest().permitAll()
            )
            
            // 配置表单登录
            .formLogin(form -> form
                // 自定义登录页面
                .loginPage("/login")
                // 登录表单提交的URL
                .loginProcessingUrl("/login")
                // 登录成功后跳转的页面
                .defaultSuccessUrl("/admin", true)
                // 登录失败后跳转的页面
                .failureUrl("/login?error")
                // 允许所有人访问登录页面
                .permitAll()
            )
            
            // 配置登出
            .logout(logout -> logout
                // 登出URL
                .logoutUrl("/logout")
                // 登出成功后跳转的页面
                .logoutSuccessUrl("/")
                // 允许所有人访问
                .permitAll()
            )
            
            // 配置异常处理
            .exceptionHandling(ex -> ex
                // 无权限时跳转的页面
                .accessDeniedPage("/403")
            );
        
        // 构建并返回SecurityFilterChain
        return http.build();
    }
}
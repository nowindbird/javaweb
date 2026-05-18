package com.blog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 跨域配置类
 * 
 * @Configuration 注解说明：
 * - 表示这是一个配置类
 * - Spring会扫描这个类，并执行其中的@Bean方法
 * 
 * CORS（跨域资源共享）说明：
 * - 浏览器的同源策略：限制从一个源加载的文档或脚本如何与另一个源的资源进行交互
 * - 同源：协议、域名、端口都相同
 * - 跨域：协议、域名、端口有一个不同就是跨域
 * 
 * 为什么需要跨域配置：
 * - 前端和后端部署在不同的域名或端口
 * - 例如：前端 http://localhost:3000，后端 http://localhost:8080
 * - 浏览器会阻止跨域请求，需要配置CORS允许跨域
 * 
 * 跨域场景：
 * - 前后端分离开发
 * - 前端调用第三方API
 * - 微服务架构
 * 
 * 开发流程：
 * 1. 配置允许的源（域名）
 * 2. 配置允许的HTTP方法
 * 3. 配置允许的请求头
 * 4. 配置是否允许携带凭证（Cookie）
 * 
 * 安全注意事项：
 * - 生产环境不要使用 * 允许所有源
 * - 应该指定具体的域名
 * - 只允许必要的HTTP方法和请求头
 */
@Configuration
public class CorsConfig {

    /**
     * 配置CORS过滤器
     * 
     * @Bean 注解说明：
     * - 表示这个方法返回的对象会被Spring管理
     * - Spring会在需要时自动注入这个Bean
     * 
     * CorsFilter 说明：
     * - Spring提供的CORS过滤器
     * - 会拦截所有请求，检查是否允许跨域
     * 
     * 配置说明：
     * 1. addAllowedOriginPattern("*"): 允许所有源访问
     * 2. addAllowedHeader("*"): 允许所有请求头
     * 3. addAllowedMethod("*"): 允许所有HTTP方法（GET、POST、PUT、DELETE等）
     * 4. setAllowCredentials(true): 允许携带凭证（Cookie）
     * 
     * 工作流程：
     * 1. 浏览器发送跨域请求
     * 2. CorsFilter检查请求是否允许跨域
     * 3. 如果允许，返回响应并添加CORS响应头
     * 4. 浏览器检查CORS响应头，决定是否允许访问
     * 
     * CORS响应头：
     * - Access-Control-Allow-Origin: 允许的源
     * - Access-Control-Allow-Methods: 允许的HTTP方法
     * - Access-Control-Allow-Headers: 允许的请求头
     * - Access-Control-Allow-Credentials: 是否允许携带凭证
     * 
     * 预检请求（OPTIONS）：
     * - 浏览器在发送复杂请求前，会先发送OPTIONS请求
     * - 询问服务器是否允许跨域
     * - 服务器返回允许的配置后，浏览器才发送真正的请求
     * 
     * @return CorsFilter CORS过滤器实例
     */
    @Bean
    public CorsFilter corsFilter() {
        // 创建CORS配置对象
        CorsConfiguration config = new CorsConfiguration();
        
        // 允许所有源访问
        // 生产环境应该指定具体的域名，例如：http://localhost:3000
        config.addAllowedOriginPattern("*");
        
        // 允许所有请求头
        // 例如：Content-Type、Authorization等
        config.addAllowedHeader("*");
        
        // 允许所有HTTP方法
        // 例如：GET、POST、PUT、DELETE、OPTIONS等
        config.addAllowedMethod("*");
        
        // 允许携带凭证（Cookie）
        // 如果设置为false，浏览器不会发送Cookie
        config.setAllowCredentials(true);
        
        // 创建URL基础的CORS配置源
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        
        // 为所有URL路径注册CORS配置
        // "/**" 表示匹配所有URL
        source.registerCorsConfiguration("/**", config);
        
        // 创建并返回CORS过滤器
        return new CorsFilter(source);
    }
}
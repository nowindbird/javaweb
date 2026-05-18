package com.blog.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置类
 * 
 * @Configuration 注解说明：
 * - 表示这是一个配置类
 * - Spring会扫描这个类，并执行其中的配置方法
 * 
 * WebMvcConfigurer 接口说明：
 * - Spring MVC的配置接口
 * - 提供了多个配置方法，可以自定义Spring MVC的行为
 * - 常用的配置方法：
 *   - addResourceHandlers: 配置静态资源处理
 *   - addViewControllers: 配置视图控制器
 *   - addInterceptors: 配置拦截器
 *   - configureMessageConverters: 配置消息转换器
 * 
 * 静态资源说明：
 * - 静态资源：CSS、JavaScript、图片、字体等
 * - Spring Boot默认从以下位置加载静态资源：
 *   - classpath:/META-INF/resources/
 *   - classpath:/resources/
 *   - classpath:/static/
 *   - classpath:/public/
 * 
 * 开发流程：
 * 1. 创建静态资源目录
 * 2. 将静态资源文件放入目录
 * 3. 配置资源处理器
 * 4. 在HTML中引用静态资源
 * 
 * 使用示例：
 * - HTML中引用：<link rel="stylesheet" href="/css/style.css">
 * - 浏览器请求：http://localhost:8080/css/style.css
 * - Spring会自动映射到：classpath:/static/css/style.css
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 配置静态资源处理器
     * 
     * ResourceHandlerRegistry 说明：
     * - 用于注册静态资源处理器
     * - 可以配置多个静态资源路径
     * 
     * addResourceHandler 方法说明：
     * - 第一个参数：URL路径模式
     * - 第二个参数：资源位置
     * 
     * 工作原理：
     * 1. 浏览器请求静态资源
     * 2. Spring根据URL路径模式匹配资源处理器
     * 3. 从配置的资源位置加载文件
     * 4. 返回文件内容给浏览器
     * 
     * 配置示例：
     * - URL路径：/static/**
     * - 资源位置：classpath:/static/
     * - 请求：http://localhost:8080/static/css/style.css
     * - 实际文件：src/main/resources/static/css/style.css
     * 
     * @param registry 资源处理器注册表
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置静态资源路径
        // /static/** 匹配所有以 /static/ 开头的URL
        // classpath:/static/ 表示从 classpath 的 static 目录加载资源
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/");
        
        // 配置图片资源路径
        // /images/** 匹配所有以 /images/ 开头的URL
        // classpath:/static/images/ 表示从 classpath 的 static/images 目录加载资源
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/");
    }
}
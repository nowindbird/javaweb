package com.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot应用启动类
 * 
 * @SpringBootApplication 注解说明：
 * - 这是一个组合注解，包含了以下三个注解的功能：
 *   1. @Configuration: 表示这是一个配置类，相当于Spring的XML配置文件
 *   2. @EnableAutoConfiguration: 启用自动配置，Spring Boot会根据项目依赖自动配置
 *   3. @ComponentScan: 自动扫描当前包及其子包下的所有组件（Controller、Service、Repository等）

 * 开发流程说明：
 * 1. 这是整个项目的入口，程序从这里开始执行
 * 2. main方法启动Spring Boot应用
 * 3. Spring Boot会自动扫描并加载所有组件
 * 4. 启动内嵌的Tomcat服务器（默认端口8080）
 * 5. 应用启动后，可以通过浏览器访问 http://localhost:8080
 */
@SpringBootApplication
public class BlogApplication {

    /**
     * 程序入口方法
     * 
     * @param args 命令行参数，可以在启动时传递配置信息
     * 
     * SpringApplication.run() 方法说明：
     * - 第一个参数：启动类的Class对象，告诉Spring Boot从哪个类开始扫描
     * - 第二个参数：命令行参数
     * - 返回值：ApplicationContext对象，代表Spring容器
     * 
     * 执行流程：
     * 1. 创建SpringApplication对象
     * 2. 准备环境（读取配置文件、设置系统属性等）
     * 3. 创建ApplicationContext（Spring容器）
     * 4. 初始化所有Bean（组件）
     * 5. 启动Tomcat服务器
     * 6. 应用开始运行
     */
    public static void main(String[] args) {
        SpringApplication.run(BlogApplication.class, args);
    }
}
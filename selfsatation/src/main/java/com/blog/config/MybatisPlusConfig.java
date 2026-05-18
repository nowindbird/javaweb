package com.blog.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 配置类
 * 
 * @Configuration 注解说明：
 * - 表示这是一个配置类
 * - Spring会扫描这个类，并执行其中的@Bean方法
 * 
 * MyBatis-Plus 说明：
 * - MyBatis-Plus是MyBatis的增强工具
 * - 在MyBatis的基础上只做增强不做改变
 * - 简化了CRUD操作，提高了开发效率
 * 
 * 主要功能：
 * - 无侵入：只做增强不做改变，引入它不会对现有工程产生影响
 * - 损耗小：启动即会自动注入基本CRUD，性能基本无损耗
 * - 强大的CRUD操作：内置通用Mapper、通用Service，通过少量配置即可实现单表大部分CRUD操作
 * - 支持Lambda形式调用：通过Lambda表达式，方便编写各类查询条件
 * - 支持主键自动生成
 * - 支持分页查询
 * 
 * 开发流程：
 * 1. 创建Mapper接口，继承BaseMapper
 * 2. 创建Service接口，继承IService
 * 3. 创建ServiceImpl实现类，继承ServiceImpl
 * 4. 使用MyBatis-Plus提供的方法进行CRUD操作
 * 
 * 使用示例：
 * - 查询：userMapper.selectById(1L)
 * - 插入：userMapper.insert(user)
 * - 更新：userMapper.updateById(user)
 * - 删除：userMapper.deleteById(1L)
 */
@Configuration
public class MybatisPlusConfig {

    /**
     * 配置MyBatis-Plus拦截器
     * 
     * MybatisPlusInterceptor 说明：
     * - MyBatis-Plus的拦截器链
     * - 可以添加多个拦截器
     * - 常用的拦截器：分页插件、乐观锁插件等
     * 
     * @Bean 注解说明：
     * - 表示这个方法返回的对象会被Spring管理
     * - Spring会在需要时自动注入这个Bean
     * 
     * 分页插件说明：
     * - PaginationInnerInterceptor: 分页插件
     * - DbType.MYSQL: 数据库类型为MySQL
     * - 支持多种数据库：MySQL、Oracle、PostgreSQL等
     * 
     * 工作原理：
     * 1. 执行分页查询时，拦截器会拦截SQL
     * 2. 自动添加LIMIT语句
     * 3. 查询总记录数
     * 4. 返回分页结果
     * 
     * 使用示例：
     * Page<Article> page = new Page<>(1, 10);
     * Page<Article> result = articleMapper.selectPage(page, null);
     * 
     * 分页结果：
     * - result.getRecords(): 当前页的数据列表
     * - result.getTotal(): 总记录数
     * - result.getCurrent(): 当前页码
     * - result.getSize(): 每页大小
     * - result.getPages(): 总页数
     * 
     * @return MybatisPlusInterceptor MyBatis-Plus拦截器实例
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        // 创建MyBatis-Plus拦截器
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        
        // 添加分页插件
        // DbType.MYSQL表示数据库类型为MySQL
        // 不同数据库的分页SQL语法不同，需要指定数据库类型
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        
        return interceptor;
    }
}
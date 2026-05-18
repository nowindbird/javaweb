package com.blog.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * MyBatis-Plus 元数据处理器
 * 
 * @Component 注解说明：
 * - 表示这是一个组件类
 * - Spring会自动扫描并注册为Bean
 * - 可以在其他类中通过@Autowired注入使用
 * 
 * MetaObjectHandler 接口说明：
 * - MyBatis-Plus提供的接口
 * - 用于自动填充字段
 * - 在插入和更新数据时，自动设置某些字段的值
 * 
 * 使用场景：
 * - 自动填充创建时间（createdAt）
 * - 自动填充更新时间（updatedAt）
 * - 自动填充创建人、更新人等
 * 
 * 优势：
 * - 避免在每个方法中手动设置时间
 * - 统一时间格式
 * - 减少代码重复
 * - 提高开发效率
 * 
 * 开发流程：
 * 1. 在实体类字段上添加 @TableField(fill = FieldFill.INSERT) 注解
 * 2. 在实体类字段上添加 @TableField(fill = FieldFill.INSERT_UPDATE) 注解
 * 3. 实现MetaObjectHandler接口
 * 4. 重写insertFill和updateFill方法
 * 5. 在方法中设置字段的值
 * 
 * 使用示例：
 * - 插入数据时，自动填充createdAt和updatedAt
 * - 更新数据时，自动填充updatedAt
 * 
 * 注意事项：
 * - 字段类型要匹配
 * - 使用strictInsertFill和strictUpdateFill方法
 * - 第一个参数：MetaObject对象
 * - 第二个参数：字段名
 * - 第三个参数：值（使用函数式编程）
 * - 第四个参数：字段类型
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 插入数据时自动填充
     * 
     * @Override 注解说明：
     * - 表示这个方法是重写父类或接口的方法
     * - 编译器会检查方法签名是否正确
     * 
     * @param metaObject 元数据对象
     * 
     * 工作流程：
     * 1. 执行插入操作（insert）
     * 2. MyBatis-Plus调用insertFill方法
     * 3. 自动填充createdAt字段
     * 4. 自动填充updatedAt字段
     * 5. 执行SQL插入语句
     * 
     * strictInsertFill 方法说明：
     * - 严格模式插入填充
     * - 只有字段上有 @TableField(fill = FieldFill.INSERT) 注解才会填充
     * - 参数说明：
     *   1. metaObject: 元数据对象
     *   2. "createdAt": 字段名
     *   3. LocalDateTime::now: 值（当前时间）
     *   4. LocalDateTime.class: 字段类型
     * 
     * LocalDateTime::now 说明：
     * - 方法引用
     * - 获取当前时间
     * - 相当于：() -> LocalDateTime.now()
     * 
     * 填充的字段：
     * - createdAt: 创建时间
     * - updatedAt: 更新时间
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        // 自动填充创建时间
        // LocalDateTime::now: 获取当前时间
        this.strictInsertFill(metaObject, "createdAt", LocalDateTime::now, LocalDateTime.class);
        
        // 自动填充更新时间
        // LocalDateTime::now: 获取当前时间
        this.strictInsertFill(metaObject, "updatedAt", LocalDateTime::now, LocalDateTime.class);
    }

    /**
     * 更新数据时自动填充
     * 
     * @Override 注解说明：
     * - 表示这个方法是重写父类或接口的方法
     * - 编译器会检查方法签名是否正确
     * 
     * @param metaObject 元数据对象
     * 
     * 工作流程：
     * 1. 执行更新操作（updateById、update等）
     * 2. MyBatis-Plus调用updateFill方法
     * 3. 自动填充updatedAt字段
     * 4. 执行SQL更新语句
     * 
     * strictUpdateFill 方法说明：
     * - 严格模式更新填充
     * - 只有字段上有 @TableField(fill = FieldFill.INSERT_UPDATE) 注解才会填充
     * - 参数说明：
     *   1. metaObject: 元数据对象
     *   2. "updatedAt": 字段名
     *   3. LocalDateTime::now: 值（当前时间）
     *   4. LocalDateTime.class: 字段类型
     * 
     * 填充的字段：
     * - updatedAt: 更新时间
     * 
     * 注意事项：
     * - 更新时只填充updatedAt，不填充createdAt
     * - createdAt应该在插入时填充，更新时保持不变
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        // 自动填充更新时间
        // LocalDateTime::now: 获取当前时间
        this.strictUpdateFill(metaObject, "updatedAt", LocalDateTime::now, LocalDateTime.class);
    }
}
package com.blog.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.blog.entity.User;
import com.blog.mapper.UserMapper;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * 自定义用户详情服务
 * 
 * @Service 注解说明：
 * - 表示这是一个服务类
 * - Spring会自动扫描并注册为Bean
 * - 可以在其他类中通过@Autowired注入使用
 * 
 * UserDetailsService 接口说明：
 * - Spring Security提供的接口
 * - 用于加载用户信息
 * - 在用户登录时，Spring Security会调用这个接口
 * 
 * 工作流程：
 * 1. 用户提交登录表单
 * 2. Spring Security调用loadUserByUsername方法
 * 3. 从数据库查询用户信息
 * 4. 返回UserDetails对象
 * 5. Spring Security验证密码
 * 6. 验证成功后，创建认证信息
 * 
 * UserDetails 接口说明：
 * - Spring Security的用户信息接口
 * - 包含用户名、密码、权限等信息
 * - Spring Security使用这个接口进行认证和授权
 * 
 * 开发流程：
 * 1. 实现UserDetailsService接口
 * 2. 重写loadUserByUsername方法
 * 3. 从数据库查询用户信息
 * 4. 封装为UserDetails对象返回
 * 
 * 使用示例：
 * - 用户登录时，Spring Security会自动调用这个类
 * - 不需要手动调用
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    /**
     * 用户Mapper
     * - 用于操作数据库中的用户表
     * - 通过构造方法注入
     */
    private final UserMapper userMapper;

    /**
     * 构造方法
     * 
     * 构造方法注入说明：
     * - Spring会自动注入UserMapper
     * - 推荐使用构造方法注入，而不是字段注入
     * - 优点：可以明确依赖关系，便于测试
     * 
     * @param userMapper 用户Mapper
     */
    public CustomUserDetailsService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 根据用户名加载用户信息
     * 
     * @Override 注解说明：
     * - 表示这个方法是重写父类或接口的方法
     * - 编译器会检查方法签名是否正确
     * 
     * @param username 用户名
     * @return UserDetails 用户详情对象
     * @throws UsernameNotFoundException 用户不存在异常
     * 
     * 工作流程：
     * 1. 根据用户名查询数据库
     * 2. 检查用户是否存在
     * 3. 检查用户状态是否正常
     * 4. 封装用户信息为UserDetails对象
     * 5. 返回UserDetails对象
     * 
     * LambdaQueryWrapper 说明：
     * - MyBatis-Plus提供的查询条件构造器
     * - 使用Lambda表达式，避免硬编码字段名
     * - 类型安全，编译时检查
     * 
     * 查询条件：
     * - eq(User::getUsername, username): 用户名等于传入的username
     * - eq(User::getStatus, 1): 用户状态等于1（正常）
     * 
     * SimpleGrantedAuthority 说明：
     * - Spring Security的权限类
     * - 用于封装用户权限
     * - 权限格式：ROLE_角色名
     * - 例如：ROLE_ADMIN、ROLE_USER
     * 
     * org.springframework.security.core.userdetails.User 说明：
     * - Spring Security提供的UserDetails实现类
     * - 用于封装用户信息
     * - 参数：用户名、密码、权限列表
     * 
     * 注意事项：
     * - 密码必须是加密后的密码
     * - 权限必须以ROLE_开头
     * - 如果用户不存在，抛出UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 根据用户名和状态查询用户
        // LambdaQueryWrapper: MyBatis-Plus的查询条件构造器
        // eq: 等于
        // User::getUsername: Lambda表达式，获取username字段
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username)
                .eq(User::getStatus, 1));

        // 如果用户不存在，抛出异常
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在或已被禁用");
        }

        // 创建UserDetails对象
        // 参数说明：
        // 1. user.getUsername(): 用户名
        // 2. user.getPassword(): 密码（加密后的）
        // 3. Collections.singletonList(...): 权限列表
        //    - SimpleGrantedAuthority: 权限对象
        //    - "ROLE_" + user.getRole(): 权限名称，必须以ROLE_开头
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }
}
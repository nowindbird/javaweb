package com.blog.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 * 
 * @RestControllerAdvice 注解说明：
 * - 这是一个组合注解，包含了 @ControllerAdvice 和 @ResponseBody
 * - @ControllerAdvice: 表示这是一个全局异常处理器，会捕获所有Controller抛出的异常
 * - @ResponseBody: 表示返回的数据会自动转换为JSON格式
 * 
 * 工作原理：
 * 1. 当Controller中抛出异常时，Spring会自动调用这个类中对应的异常处理方法
 * 2. @ExceptionHandler注解指定了要处理的异常类型
 * 3. 异常处理方法返回统一格式的错误信息
 * 
 * 优势：
 * - 避免在每个Controller中重复编写try-catch
 * - 统一错误处理逻辑
 * - 返回格式统一的错误信息
 * 
 * 开发流程：
 * 1. 在Controller中直接抛出异常，不需要try-catch
 * 2. GlobalExceptionHandler会自动捕获并处理
 * 3. 返回友好的错误信息给前端
 * 
 * 使用示例：
 * - 在Service中：throw new BizException("用户名不存在");
 * - GlobalExceptionHandler会捕获并返回：{"code": 500, "message": "用户名不存在", "data": null}
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理业务异常
     * 
     * @ExceptionHandler 注解说明：
     * - 指定这个方法处理 BizException 类型的异常
     * - BizException.class 是 BizException 类的 Class 对象
     * - 当抛出 BizException 时，会自动调用这个方法
     * 
     * 参数说明：
     * - BizException e: 捕获到的异常对象
     * 
     * 返回值说明：
     * - ResponseEntity: Spring的响应对象，可以设置HTTP状态码
     * - Result<Void>: 统一返回格式，Void表示没有返回数据
     * 
     * 执行流程：
     * 1. 捕获 BizException 异常
     * 2. 获取异常的状态码和错误信息
     * 3. 返回统一的错误格式
     * 
     * 使用示例：
     * throw new BizException("文章不存在");
     * 返回：{"code": 500, "message": "文章不存在", "data": null}
     */
    @ExceptionHandler(BizException.class)
    public ResponseEntity<Result<Void>> handleBizException(BizException e) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(Result.error(e.getCode(), e.getMessage()));
    }

    /**
     * 处理登录凭证异常
     * 
     * 异常说明：
     * - BadCredentialsException: Spring Security抛出的异常
     * - 当用户名或密码错误时，会抛出这个异常
     * 
     * 参数说明：
     * - BadCredentialsException e: 捕获到的异常对象
     * 
     * 返回值说明：
     * - 状态码：200（虽然登录失败，但请求成功）
     * - 错误码：401（表示未认证）
     * - 错误信息："用户名或密码错误"
     * 
     * 执行流程：
     * 1. 捕获 BadCredentialsException 异常
     * 2. 返回友好的错误信息
     * 
     * 使用示例：
     * 用户登录时输入错误的用户名或密码
     * 返回：{"code": 401, "message": "用户名或密码错误", "data": null}
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Result<Void>> handleBadCredentialsException(BadCredentialsException e) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(Result.error(401, "用户名或密码错误"));
    }

    /**
     * 处理权限拒绝异常
     * 
     * 异常说明：
     * - AccessDeniedException: Spring Security抛出的异常
     * - 当用户没有权限访问某个资源时，会抛出这个异常
     * 
     * 参数说明：
     * - AccessDeniedException e: 捕获到的异常对象
     * 
     * 返回值说明：
     * - 状态码：403（表示禁止访问）
     * - 错误码：403
     * - 错误信息："无权访问"
     * 
     * 执行流程：
     * 1. 捕获 AccessDeniedException 异常
     * 2. 返回权限错误信息
     * 
     * 使用示例：
     * 普通用户尝试访问管理员页面
     * 返回：{"code": 403, "message": "无权访问", "data": null}
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Result<Void>> handleAccessDeniedException(AccessDeniedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(Result.error(403, "无权访问"));
    }

    /**
     * 处理所有其他异常
     * 
     * 异常说明：
     * - Exception: 所有异常的父类
     * - 这个方法会捕获所有未被上面方法处理的异常
     * - 作为最后的兜底处理
     * 
     * 参数说明：
     * - Exception e: 捕获到的异常对象
     * 
     * 返回值说明：
     * - 状态码：500（服务器内部错误）
     * - 错误码：500
     * - 错误信息："服务器内部错误"
     * 
     * 执行流程：
     * 1. 捕获所有未被处理的异常
     * 2. 打印异常堆栈信息（用于调试）
     * 3. 返回通用的错误信息
     * 
     * 注意事项：
     * - e.printStackTrace() 会打印异常堆栈，方便调试
     * - 生产环境中应该使用日志框架（如SLF4J）记录日志
     * - 不要把详细的错误信息返回给用户，避免泄露系统信息
     * 
     * 使用示例：
     * 数据库连接失败、空指针异常等
     * 返回：{"code": 500, "message": "服务器内部错误", "data": null}
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handleException(Exception e) {
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Result.error("服务器内部错误"));
    }
}
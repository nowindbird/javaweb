package com.blog.common;

/**
 * 业务异常类
 * 
 * 继承关系说明：
 * - extends RuntimeException: 继承运行时异常
 * - RuntimeException是Java的运行时异常，不需要强制捕获
 * - 这样设计的好处是：抛出异常时不需要try-catch，代码更简洁
 * 
 * 与普通异常的区别：
 * - 普通异常（Exception）：必须捕获或声明抛出
 * - 运行时异常（RuntimeException）：不需要捕获，可以选择处理
 * 
 * 使用场景：
 * - 当业务逻辑出现问题时，抛出这个异常
 * - 例如：用户名不存在、密码错误、参数不合法等
 * - GlobalExceptionHandler会捕获这个异常并返回友好的错误信息
 * 
 * 使用示例：
 * - throw new BizException("用户名不存在");
 * - throw new BizException(400, "参数错误");
 */
public class BizException extends RuntimeException {

    /**
     * 异常状态码
     * - 用于标识具体的错误类型
     * - Integer是int的包装类，可以为null
     * - int的默认值是0，这里设置默认值为500（服务器内部错误）
     * 
     * 常用状态码：
     * - 400: 请求参数错误
     * - 401: 未登录
     * - 403: 无权限
     * - 404: 资源不存在
     * - 500: 服务器内部错误
     */
    private Integer code;

    /**
     * 构造方法：只指定错误信息
     * - 状态码默认为500
     * - 用于不需要自定义状态码的场景
     * 
     * @param message 错误信息，用于告诉用户发生了什么错误
     * 
     * 使用示例：
     * throw new BizException("用户名或密码错误");
     */
    public BizException(String message) {
        super(message);
        this.code = 500;
    }

    /**
     * 构造方法：指定状态码和错误信息
     * - 用于需要自定义状态码的场景
     * 
     * @param code 状态码，用于标识错误类型
     * @param message 错误信息，用于告诉用户发生了什么错误
     * 
     * 使用示例：
     * throw new BizException(400, "参数错误");
     * throw new BizException(404, "文章不存在");
     */
    public BizException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 获取异常状态码
     * - GlobalExceptionHandler会调用这个方法获取状态码
     * 
     * @return 异常状态码
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 设置异常状态码
     * - 用于修改状态码
     * 
     * @param code 新的状态码
     */
    public void setCode(Integer code) {
        this.code = code;
    }
}
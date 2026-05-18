package com.blog.common;

/**
 * 统一返回结果封装类
 * 
 * 作用说明：
 * - 在Web开发中，我们需要统一API的返回格式，方便前端处理
 * - 这个类封装了所有API的返回结果，包含三个字段：
 *   1. code: 状态码，200表示成功，其他表示失败
 *   2. message: 提示信息，告诉用户操作结果
 *   3. data: 返回的数据，可以是任意类型
 * 
 * 泛型说明：
 * - <T> 表示这是一个泛型类，T可以是任意类型
 * - 这样设计的好处是可以返回不同类型的数据
 * - 例如：Result<String> 返回字符串，Result<Article> 返回文章对象
 * 
 * 使用示例：
 * - 成功返回数据：Result.success(article)
 * - 成功返回提示：Result.success("操作成功")
 * - 失败返回错误：Result.error("操作失败")
 */
public class Result<T> {

    /**
     * 状态码
     * - 200: 成功
     * - 400: 请求参数错误
     * - 401: 未登录
     * - 403: 无权限
     * - 500: 服务器内部错误
     */
    private Integer code;

    /**
     * 提示信息
     * - 用于告诉用户操作结果
     * - 例如："操作成功"、"用户名或密码错误"等
     */
    private String message;

    /**
     * 返回的数据
     * - 可以是任意类型的数据
     * - 例如：文章列表、文章详情、用户信息等
     */
    private T data;

    /**
     * 无参构造方法
     * - 用于创建空的Result对象
     * - 通常用于序列化/反序列化
     */
    public Result() {
    }

    /**
     * 全参构造方法
     * - 用于创建包含所有字段的Result对象
     * 
     * @param code 状态码
     * @param message 提示信息
     * @param data 返回的数据
     */
    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 成功返回数据
     * - 使用泛型方法，可以返回任意类型的数据
     * - 状态码默认为200，提示信息默认为"success"
     * 
     * @param data 要返回的数据
     * @return Result对象
     * 
     * 使用示例：
     * Result<Article> result = Result.success(article);
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    /**
     * 成功返回提示信息
     * - 用于只需要返回提示信息，不需要返回数据的场景
     * - 状态码默认为200
     * 
     * @param message 提示信息
     * @return Result对象
     * 
     * 使用示例：
     * Result<Void> result = Result.success("删除成功");
     */
    public static Result<Void> success(String message) {
        return new Result<>(200, message, null);
    }

    /**
     * 成功返回提示信息和数据
     * - 用于需要同时返回提示信息和数据的场景
     * - 状态码默认为200
     * 
     * @param message 提示信息
     * @param data 返回的数据
     * @return Result对象
     * 
     * 使用示例：
     * Result<Article> result = Result.success("查询成功", article);
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }

    /**
     * 失败返回错误信息
     * - 用于返回自定义状态码和错误信息
     * 
     * @param code 状态码
     * @param message 错误信息
     * @return Result对象
     * 
     * 使用示例：
     * Result<Void> result = Result.error(400, "参数错误");
     */
    public static Result<Void> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    /**
     * 失败返回错误信息
     * - 用于返回错误信息，状态码默认为500
     * 
     * @param message 错误信息
     * @return Result对象
     * 
     * 使用示例：
     * Result<Void> result = Result.error("服务器错误");
     */
    public static Result<Void> error(String message) {
        return new Result<>(500, message, null);
    }

    // Getter和Setter方法
    // 这些方法用于获取和设置私有字段的值
    // Spring框架会使用这些方法来访问对象的属性

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
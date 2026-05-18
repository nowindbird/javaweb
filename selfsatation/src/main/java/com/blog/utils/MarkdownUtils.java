package com.blog.utils;

import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;
import com.vladsch.flexmark.util.data.MutableDataSet;

/**
 * Markdown 工具类
 * 
 * Markdown 说明：
 * - Markdown是一种轻量级标记语言
 * - 允许人们使用易读易写的纯文本格式编写文档
 * - 然后转换成有效的XHTML（或者HTML）文档
 * 
 * Flexmark 说明：
 * - Flexmark是一个高性能的Markdown解析器
 * - 支持CommonMark规范
 * - 支持扩展功能（表格、任务列表等）
 * 
 * 使用场景：
 * - 博客文章内容
 * - 评论内容
 * - 用户简介
 * 
 * 开发流程：
 * 1. 用户使用Markdown格式编写内容
 * 2. 保存到数据库（Markdown格式）
 * 3. 显示时转换为HTML
 * 4. 前端渲染HTML
 * 
 * Markdown语法示例：
 * - 标题：# 一级标题
 * - 列表：- 列表项
 * - 代码：```代码```
 * - 链接：[链接文本](URL)
 * - 图片：![图片描述](URL)
 */
public class MarkdownUtils {

    /**
     * Markdown解析器
     * - 用于将Markdown文本解析为抽象语法树（AST）
     * - 静态变量，全局共享
     */
    private static final Parser PARSER;

    /**
     * HTML渲染器
     * - 用于将抽象语法树渲染为HTML
     * - 静态变量，全局共享
     */
    private static final HtmlRenderer RENDERER;

    /**
     * 静态代码块
     * - 在类加载时执行一次
     * - 用于初始化静态变量
     * 
     * 配置说明：
     * - GENERATE_HEADER_ID: 为标题生成ID
     * - RENDER_HEADER_ID: 渲染标题ID
     * 
     * 作用：
     * - 为每个标题生成唯一的ID
     * - 用于生成目录导航
     * - 用于页面内跳转
     */
    static {
        // 创建配置对象
        MutableDataSet options = new MutableDataSet();
        
        // 为标题生成ID
        options.set(HtmlRenderer.GENERATE_HEADER_ID, true);
        
        // 渲染标题ID
        options.set(HtmlRenderer.RENDER_HEADER_ID, true);
        
        // 创建解析器和渲染器
        PARSER = Parser.builder(options).build();
        RENDERER = HtmlRenderer.builder(options).build();
    }

    /**
     * 将Markdown转换为HTML
     * 
     * @param markdown Markdown格式的文本
     * @return HTML格式的文本
     * 
     * 工作流程：
     * 1. 检查输入是否为空
     * 2. 使用解析器解析Markdown文本
     * 3. 生成抽象语法树（AST）
     * 4. 使用渲染器将AST渲染为HTML
     * 5. 返回HTML文本
     * 
     * 转换示例：
     * - Markdown: # 标题
     * - HTML: <h1>标题</h1>
     * 
     * - Markdown: **粗体**
     * - HTML: <strong>粗体</strong>
     * 
     * - Markdown: ```代码```
     * - HTML: <pre><code>代码</code></pre>
     * 
     * 注意事项：
     * - 输入为null或空字符串时，返回空字符串
     * - 使用静态变量，避免重复创建解析器和渲染器
     * - 提高性能
     */
    public static String markdownToHtml(String markdown) {
        // 检查输入是否为空
        if (markdown == null || markdown.isEmpty()) {
            return "";
        }
        
        // 解析Markdown文本
        // 生成抽象语法树（AST）
        Node document = PARSER.parse(markdown);
        
        // 渲染为HTML
        return RENDERER.render(document);
    }

    /**
     * 计算阅读时间
     * 
     * @param content 文章内容
     * @return 阅读时间（分钟）
     * 
     * 计算规则：
     * - 中文：每个字符算1个字
     * - 英文：每2个字符算1个字
     * - 阅读速度：每分钟400字
     * - 最小阅读时间：1分钟
     * 
     * 工作流程：
     * 1. 检查输入是否为空
     * 2. 统计中文字符数
     * 3. 统计英文字符数
     * 4. 计算总字数
     * 5. 计算阅读时间
     * 6. 返回阅读时间
     * 
     * 正则表达式说明：
     * - [\\x00-\\xff]: ASCII字符（英文、数字、符号）
     * - [^\\x00-\\xff]: 非ASCII字符（中文、日文、韩文等）
     * 
     * 计算示例：
     * - 中文100字：100 / 400 = 0.25分钟 -> 1分钟
     * - 英文200字符：200 / 2 / 400 = 0.25分钟 -> 1分钟
     * - 中文400字：400 / 400 = 1分钟
     * - 中文800字：800 / 400 = 2分钟
     * 
     * 注意事项：
     * - 输入为null或空字符串时，返回5分钟（默认值）
     * - 使用Math.max确保最小阅读时间为1分钟
     * - 使用Math.ceil向上取整
     */
    public static int calculateReadTime(String content) {
        // 检查输入是否为空
        if (content == null || content.isEmpty()) {
            return 5;
        }
        
        // 统计中文字符数
        // [\\x00-\\xff]: ASCII字符
        // replaceAll: 替换所有ASCII字符为空字符串
        // length: 剩余的字符数就是中文字符数
        int chineseChars = content.replaceAll("[\\x00-\\xff]", "").length();
        
        // 统计英文字符数
        // [^\\x00-\\xff]: 非ASCII字符
        // replaceAll: 替换所有非ASCII字符为空字符串
        // length: 剩余的字符数就是英文字符数
        int englishChars = content.replaceAll("[^\\x00-\\xff]", "").length();
        
        // 计算总字数
        // 中文字符：每个算1个字
        // 英文字符：每2个字符算1个字
        int totalWords = chineseChars + (englishChars / 2);
        
        // 计算阅读时间
        // 阅读速度：每分钟400字
        // Math.ceil: 向上取整
        // Math.max: 确保最小阅读时间为1分钟
        return Math.max(1, (int) Math.ceil(totalWords / 400.0));
    }
}
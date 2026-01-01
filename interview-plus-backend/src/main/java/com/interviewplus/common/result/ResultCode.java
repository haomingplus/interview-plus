package com.interviewplus.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 响应码枚举类
 * <p>
 * 定义所有API响应的状态码和对应消息
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    // ==================== 成功状态码 ====================
    /**
     * 操作成功
     */
    SUCCESS(200, "操作成功"),

    // ==================== 客户端错误 4xx ====================
    /**
     * 请求参数错误
     */
    BAD_REQUEST(400, "请求参数错误"),

    /**
     * 未授权（未登录或Token无效）
     */
    UNAUTHORIZED(401, "未授权，请先登录"),

    /**
     * 访问被禁止（权限不足）
     */
    FORBIDDEN(403, "访问被禁止，权限不足"),

    /**
     * 资源未找到
     */
    NOT_FOUND(404, "资源未找到"),

    /**
     * 请求方法不支持
     */
    METHOD_NOT_ALLOWED(405, "请求方法不支持"),

    /**
     * 请求超时
     */
    REQUEST_TIMEOUT(408, "请求超时"),

    /**
     * 请求过于频繁
     */
    TOO_MANY_REQUESTS(429, "请求过于频繁，请稍后再试"),

    // ==================== 服务端错误 5xx ====================
    /**
     * 服务器内部错误
     */
    FAILED(500, "操作失败"),

    /**
     * 服务器内部错误
     */
    INTERNAL_ERROR(500, "服务器内部错误"),

    /**
     * 服务不可用
     */
    SERVICE_UNAVAILABLE(503, "服务暂不可用"),

    // ==================== 业务错误码 1xxx ====================
    // 用户相关 1001-1099
    /**
     * 用户不存在
     */
    USER_NOT_FOUND(1001, "用户不存在"),

    /**
     * 用户名已存在
     */
    USERNAME_EXISTS(1002, "用户名已存在"),

    /**
     * 邮箱已被注册
     */
    EMAIL_EXISTS(1003, "邮箱已被注册"),

    /**
     * 手机号已被注册
     */
    PHONE_EXISTS(1004, "手机号已被注册"),

    /**
     * 密码错误
     */
    PASSWORD_ERROR(1005, "密码错误"),

    /**
     * 用户已被禁用
     */
    USER_DISABLED(1006, "用户已被禁用"),

    /**
     * 旧密码错误
     */
    OLD_PASSWORD_ERROR(1007, "旧密码错误"),

    /**
     * 两次密码不一致
     */
    PASSWORD_NOT_MATCH(1008, "两次密码不一致"),

    // 验证码相关 1101-1199
    /**
     * 验证码错误
     */
    VERIFICATION_CODE_ERROR(1101, "验证码错误"),

    /**
     * 验证码已过期
     */
    VERIFICATION_CODE_EXPIRED(1102, "验证码已过期"),

    /**
     * 验证码发送过于频繁
     */
    VERIFICATION_CODE_FREQUENT(1103, "验证码发送过于频繁"),

    // Token相关 1201-1299
    /**
     * Token已过期
     */
    TOKEN_EXPIRED(1201, "Token已过期，请重新登录"),

    /**
     * Token无效
     */
    TOKEN_INVALID(1202, "Token无效"),

    /**
     * Token刷新失败
     */
    TOKEN_REFRESH_FAILED(1203, "Token刷新失败"),

    // 文章相关 2001-2099
    /**
     * 文章不存在
     */
    ARTICLE_NOT_FOUND(2001, "文章不存在"),

    /**
     * 文章已删除
     */
    ARTICLE_DELETED(2002, "文章已删除"),

    /**
     * 无权操作此文章
     */
    ARTICLE_NO_PERMISSION(2003, "无权操作此文章"),

    /**
     * 文章标题不能为空
     */
    ARTICLE_TITLE_EMPTY(2004, "文章标题不能为空"),

    /**
     * 文章内容不能为空
     */
    ARTICLE_CONTENT_EMPTY(2005, "文章内容不能为空"),

    /**
     * 需要访问密码
     */
    ARTICLE_PASSWORD_REQUIRED(2006, "该文章需要访问密码"),

    /**
     * 访问密码错误
     */
    ARTICLE_PASSWORD_ERROR(2007, "访问密码错误"),

    // 分类相关 2101-2199
    /**
     * 分类不存在
     */
    CATEGORY_NOT_FOUND(2101, "分类不存在"),

    /**
     * 分类名已存在
     */
    CATEGORY_EXISTS(2102, "分类名已存在"),

    // 标签相关 2201-2299
    /**
     * 标签不存在
     */
    TAG_NOT_FOUND(2201, "标签不存在"),

    /**
     * 标签名已存在
     */
    TAG_EXISTS(2202, "标签名已存在"),

    // 评论相关 3001-3099
    /**
     * 评论不存在
     */
    COMMENT_NOT_FOUND(3001, "评论不存在"),

    /**
     * 无权操作此评论
     */
    COMMENT_NO_PERMISSION(3002, "无权操作此评论"),

    /**
     * 评论内容不能为空
     */
    COMMENT_CONTENT_EMPTY(3003, "评论内容不能为空"),

    /**
     * 文章不允许评论
     */
    ARTICLE_COMMENT_DISABLED(3004, "该文章不允许评论"),

    // 互动相关 4001-4099
    /**
     * 已经点赞过了
     */
    ALREADY_LIKED(4001, "已经点赞过了"),

    /**
     * 尚未点赞
     */
    NOT_LIKED(4002, "尚未点赞"),

    /**
     * 已经收藏过了
     */
    ALREADY_COLLECTED(4003, "已经收藏过了"),

    /**
     * 尚未收藏
     */
    NOT_COLLECTED(4004, "尚未收藏"),

    /**
     * 已经关注过了
     */
    ALREADY_FOLLOWED(4005, "已经关注过了"),

    /**
     * 尚未关注
     */
    NOT_FOLLOWED(4006, "尚未关注"),

    /**
     * 不能关注自己
     */
    CANNOT_FOLLOW_SELF(4007, "不能关注自己"),

    // 文件相关 5001-5099
    /**
     * 文件上传失败
     */
    FILE_UPLOAD_FAILED(5001, "文件上传失败"),

    /**
     * 文件类型不支持
     */
    FILE_TYPE_NOT_SUPPORTED(5002, "文件类型不支持"),

    /**
     * 文件大小超出限制
     */
    FILE_SIZE_EXCEEDED(5003, "文件大小超出限制");

    /**
     * 响应码
     */
    private final Integer code;

    /**
     * 响应消息
     */
    private final String message;
}

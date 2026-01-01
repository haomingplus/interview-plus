package com.interviewplus.common.constant;

/**
 * 通用常量类
 * <p>
 * 定义系统中使用的各种常量
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
public class CommonConstant {

    /**
     * 私有构造函数，防止实例化
     */
    private CommonConstant() {
        throw new IllegalStateException("常量类不允许实例化");
    }

    // ==================== 状态常量 ====================
    /**
     * 状态：启用
     */
    public static final Integer STATUS_ENABLED = 1;

    /**
     * 状态：禁用
     */
    public static final Integer STATUS_DISABLED = 0;

    /**
     * 删除标记：未删除
     */
    public static final Integer NOT_DELETED = 0;

    /**
     * 删除标记：已删除
     */
    public static final Integer DELETED = 1;

    // ==================== 分页常量 ====================
    /**
     * 默认页码
     */
    public static final Integer DEFAULT_PAGE_NUM = 1;

    /**
     * 默认每页条数
     */
    public static final Integer DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大每页条数
     */
    public static final Integer MAX_PAGE_SIZE = 100;

    // ==================== 用户常量 ====================
    /**
     * 用户角色：普通用户
     */
    public static final String ROLE_USER = "user";

    /**
     * 用户角色：管理员
     */
    public static final String ROLE_ADMIN = "admin";

    /**
     * 性别：未知
     */
    public static final Integer GENDER_UNKNOWN = 0;

    /**
     * 性别：男
     */
    public static final Integer GENDER_MALE = 1;

    /**
     * 性别：女
     */
    public static final Integer GENDER_FEMALE = 2;

    // ==================== 文章常量 ====================
    /**
     * 文章类型：原创
     */
    public static final Integer ARTICLE_TYPE_ORIGINAL = 1;

    /**
     * 文章类型：转载
     */
    public static final Integer ARTICLE_TYPE_REPOST = 2;

    /**
     * 文章类型：翻译
     */
    public static final Integer ARTICLE_TYPE_TRANSLATION = 3;

    /**
     * 文章状态：草稿
     */
    public static final Integer ARTICLE_STATUS_DRAFT = 0;

    /**
     * 文章状态：已发布
     */
    public static final Integer ARTICLE_STATUS_PUBLISHED = 1;

    /**
     * 文章状态：待审核
     */
    public static final Integer ARTICLE_STATUS_PENDING = 2;

    /**
     * 文章状态：已下架
     */
    public static final Integer ARTICLE_STATUS_OFFLINE = 3;

    /**
     * 可见范围：公开
     */
    public static final Integer VISIBILITY_PUBLIC = 1;

    /**
     * 可见范围：仅自己可见
     */
    public static final Integer VISIBILITY_PRIVATE = 2;

    /**
     * 可见范围：粉丝可见
     */
    public static final Integer VISIBILITY_FOLLOWERS = 3;

    /**
     * 可见范围：需要密码
     */
    public static final Integer VISIBILITY_PASSWORD = 4;

    // ==================== 评论常量 ====================
    /**
     * 评论状态：待审核
     */
    public static final Integer COMMENT_STATUS_PENDING = 0;

    /**
     * 评论状态：正常
     */
    public static final Integer COMMENT_STATUS_NORMAL = 1;

    /**
     * 评论状态：已删除
     */
    public static final Integer COMMENT_STATUS_DELETED = 2;

    // ==================== 互动常量 ====================
    /**
     * 点赞目标类型：文章
     */
    public static final Integer LIKE_TARGET_ARTICLE = 1;

    /**
     * 点赞目标类型：评论
     */
    public static final Integer LIKE_TARGET_COMMENT = 2;

    // ==================== 通知常量 ====================
    /**
     * 通知类型：评论
     */
    public static final String NOTIFY_TYPE_COMMENT = "comment";

    /**
     * 通知类型：点赞
     */
    public static final String NOTIFY_TYPE_LIKE = "like";

    /**
     * 通知类型：关注
     */
    public static final String NOTIFY_TYPE_FOLLOW = "follow";

    /**
     * 通知类型：系统
     */
    public static final String NOTIFY_TYPE_SYSTEM = "system";

    // ==================== 验证码常量 ====================
    /**
     * 验证码类型：注册
     */
    public static final Integer CODE_TYPE_REGISTER = 1;

    /**
     * 验证码类型：登录
     */
    public static final Integer CODE_TYPE_LOGIN = 2;

    /**
     * 验证码类型：找回密码
     */
    public static final Integer CODE_TYPE_RESET_PASSWORD = 3;

    /**
     * 验证码类型：绑定手机/邮箱
     */
    public static final Integer CODE_TYPE_BINDL = 4;

    // ==================== 主题常量 ====================
    /**
     * 主题：深色
     */
    public static final String THEME_DARK = "dark";

    /**
     * 主题：浅色
     */
    public static final String THEME_LIGHT = "light";

    /**
     * 主题：跟随系统
     */
    public static final String THEME_SYSTEM = "system";
}

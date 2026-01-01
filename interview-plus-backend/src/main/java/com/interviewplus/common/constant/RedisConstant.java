package com.interviewplus.common.constant;

/**
 * Redis缓存常量类
 * <p>
 * 定义Redis中使用的key前缀和过期时间
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
public class RedisConstant {

    /**
     * 私有构造函数，防止实例化
     */
    private RedisConstant() {
        throw new IllegalStateException("常量类不允许实例化");
    }

    // ==================== Key前缀 ====================
    /**
     * 项目前缀
     */
    public static final String PREFIX = "interview:";

    /**
     * 用户Token缓存前缀
     */
    public static final String USER_TOKEN = PREFIX + "user:token:";

    /**
     * 用户信息缓存前缀
     */
    public static final String USER_INFO = PREFIX + "user:info:";

    /**
     * 验证码缓存前缀
     */
    public static final String VERIFICATION_CODE = PREFIX + "code:";

    /**
     * 文章浏览量缓存前缀
     */
    public static final String ARTICLE_VIEW_COUNT = PREFIX + "article:view:";

    /**
     * 文章点赞数缓存前缀
     */
    public static final String ARTICLE_LIKE_COUNT = PREFIX + "article:like:";

    /**
     * 用户点赞记录缓存前缀
     */
    public static final String USER_LIKE = PREFIX + "user:like:";

    /**
     * 用户收藏记录缓存前缀
     */
    public static final String USER_COLLECT = PREFIX + "user:collect:";

    /**
     * 热门文章缓存key
     */
    public static final String HOT_ARTICLES = PREFIX + "article:hot";

    /**
     * 热门标签缓存key
     */
    public static final String HOT_TAGS = PREFIX + "tag:hot";

    /**
     * 分类列表缓存key
     */
    public static final String CATEGORY_LIST = PREFIX + "category:list";

    /**
     * 用户登录失败次数缓存前缀
     */
    public static final String LOGIN_FAIL_COUNT = PREFIX + "login:fail:";

    /**
     * 用户登录锁定缓存前缀
     */
    public static final String LOGIN_LOCKED = PREFIX + "login:locked:";

    // ==================== 过期时间（秒） ====================
    /**
     * 默认过期时间：1小时
     */
    public static final long DEFAULT_EXPIRE = 3600L;

    /**
     * 验证码过期时间：5分钟
     */
    public static final long CODE_EXPIRE = 300L;

    /**
     * Token过期时间：7天
     */
    public static final long TOKEN_EXPIRE = 7 * 24 * 3600L;

    /**
     * 用户信息过期时间：30分钟
     */
    public static final long USER_INFO_EXPIRE = 1800L;

    /**
     * 热门文章过期时间：1小时
     */
    public static final long HOT_ARTICLES_EXPIRE = 3600L;

    /**
     * 分类列表过期时间：24小时
     */
    public static final long CATEGORY_LIST_EXPIRE = 24 * 3600L;

    /**
     * 登录失败次数过期时间：30分钟
     */
    public static final long LOGIN_FAIL_EXPIRE = 1800L;

    /**
     * 登录锁定过期时间：30分钟
     */
    public static final long LOGIN_LOCKED_EXPIRE = 1800L;

    /**
     * 最大登录失败次数
     */
    public static final int MAX_LOGIN_FAIL_COUNT = 5;
}

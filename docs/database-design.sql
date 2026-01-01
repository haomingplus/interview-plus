-- ============================================
-- Interview Plus 数据库设计
-- 数据库：MySQL 8.0
-- 表前缀：t_
-- 字符集：utf8mb4
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS interview_plus DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE interview_plus;

-- ============================================
-- 1. 用户表 (t_user)
-- 存储用户基本信息
-- ============================================
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码（BCrypt加密）',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `avatar` VARCHAR(500) DEFAULT NULL COMMENT '头像URL',
    `gender` TINYINT DEFAULT 0 COMMENT '性别：0-未知，1-男，2-女',
    `birthday` DATE DEFAULT NULL COMMENT '生日',
    `bio` VARCHAR(500) DEFAULT NULL COMMENT '个人简介',
    `company` VARCHAR(100) DEFAULT NULL COMMENT '公司',
    `position` VARCHAR(100) DEFAULT NULL COMMENT '职位',
    `location` VARCHAR(100) DEFAULT NULL COMMENT '所在地',
    `website` VARCHAR(255) DEFAULT NULL COMMENT '个人网站',
    `github` VARCHAR(255) DEFAULT NULL COMMENT 'GitHub链接',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-正常',
    `role` VARCHAR(20) DEFAULT 'user' COMMENT '角色：user-普通用户，admin-管理员',
    `article_count` INT DEFAULT 0 COMMENT '文章数量',
    `follower_count` INT DEFAULT 0 COMMENT '粉丝数量',
    `following_count` INT DEFAULT 0 COMMENT '关注数量',
    `like_count` INT DEFAULT 0 COMMENT '获赞数量',
    `last_login_time` DATETIME DEFAULT NULL COMMENT '最后登录时间',
    `last_login_ip` VARCHAR(50) DEFAULT NULL COMMENT '最后登录IP',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    UNIQUE KEY `uk_email` (`email`),
    UNIQUE KEY `uk_phone` (`phone`),
    KEY `idx_status` (`status`),
    KEY `idx_created_time` (`created_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- ============================================
-- 2. 分类表 (t_category)
-- 存储文章分类信息
-- ============================================
DROP TABLE IF EXISTS `t_category`;
CREATE TABLE `t_category` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
    `slug` VARCHAR(50) NOT NULL COMMENT '分类别名（URL友好）',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '分类描述',
    `icon` VARCHAR(255) DEFAULT NULL COMMENT '分类图标',
    `parent_id` BIGINT DEFAULT 0 COMMENT '父分类ID，0表示顶级分类',
    `sort` INT DEFAULT 0 COMMENT '排序值，越小越靠前',
    `article_count` INT DEFAULT 0 COMMENT '文章数量',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_slug` (`slug`),
    KEY `idx_parent_id` (`parent_id`),
    KEY `idx_sort` (`sort`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='分类表';

-- ============================================
-- 3. 标签表 (t_tag)
-- 存储文章标签信息
-- ============================================
DROP TABLE IF EXISTS `t_tag`;
CREATE TABLE `t_tag` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '标签ID',
    `name` VARCHAR(50) NOT NULL COMMENT '标签名称',
    `slug` VARCHAR(50) NOT NULL COMMENT '标签别名',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '标签描述',
    `icon` VARCHAR(255) DEFAULT NULL COMMENT '标签图标',
    `color` VARCHAR(20) DEFAULT NULL COMMENT '标签颜色',
    `article_count` INT DEFAULT 0 COMMENT '文章数量',
    `follower_count` INT DEFAULT 0 COMMENT '关注人数',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`),
    UNIQUE KEY `uk_slug` (`slug`),
    KEY `idx_article_count` (`article_count`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='标签表';

-- ============================================
-- 4. 话题表 (t_topic)
-- 存储话题信息
-- ============================================
DROP TABLE IF EXISTS `t_topic`;
CREATE TABLE `t_topic` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '话题ID',
    `name` VARCHAR(100) NOT NULL COMMENT '话题名称',
    `slug` VARCHAR(100) NOT NULL COMMENT '话题别名',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '话题描述',
    `cover` VARCHAR(500) DEFAULT NULL COMMENT '话题封面',
    `article_count` INT DEFAULT 0 COMMENT '文章数量',
    `follower_count` INT DEFAULT 0 COMMENT '关注人数',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `is_hot` TINYINT DEFAULT 0 COMMENT '是否热门：0-否，1-是',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`),
    UNIQUE KEY `uk_slug` (`slug`),
    KEY `idx_is_hot` (`is_hot`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='话题表';

-- ============================================
-- 5. 文章表 (t_article)
-- 存储文章主体信息
-- ============================================
DROP TABLE IF EXISTS `t_article`;
CREATE TABLE `t_article` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '文章ID',
    `user_id` BIGINT NOT NULL COMMENT '作者ID',
    `category_id` BIGINT DEFAULT NULL COMMENT '分类ID',
    `title` VARCHAR(200) NOT NULL COMMENT '文章标题',
    `summary` VARCHAR(500) DEFAULT NULL COMMENT '文章摘要',
    `content` LONGTEXT NOT NULL COMMENT '文章内容（Markdown）',
    `content_html` LONGTEXT DEFAULT NULL COMMENT '文章内容（HTML渲染后）',
    `cover` VARCHAR(500) DEFAULT NULL COMMENT '封面图片URL',
    `word_count` INT DEFAULT 0 COMMENT '字数统计',
    `read_time` INT DEFAULT 0 COMMENT '预计阅读时间（分钟）',
    `article_type` TINYINT DEFAULT 1 COMMENT '文章类型：1-原创，2-转载，3-翻译',
    `source_url` VARCHAR(500) DEFAULT NULL COMMENT '原文链接（转载/翻译时）',
    `source_author` VARCHAR(100) DEFAULT NULL COMMENT '原作者（转载/翻译时）',
    `copyright_statement` VARCHAR(500) DEFAULT NULL COMMENT '创作声明/版权声明',
    `visibility` TINYINT DEFAULT 1 COMMENT '可见范围：1-公开，2-仅自己可见，3-粉丝可见，4-需要密码',
    `access_password` VARCHAR(50) DEFAULT NULL COMMENT '访问密码（visibility=4时）',
    `is_top` TINYINT DEFAULT 0 COMMENT '是否置顶：0-否，1-是',
    `is_featured` TINYINT DEFAULT 0 COMMENT '是否精选：0-否，1-是',
    `allow_comment` TINYINT DEFAULT 1 COMMENT '是否允许评论：0-否，1-是',
    `view_count` INT DEFAULT 0 COMMENT '浏览量',
    `like_count` INT DEFAULT 0 COMMENT '点赞数',
    `comment_count` INT DEFAULT 0 COMMENT '评论数',
    `collect_count` INT DEFAULT 0 COMMENT '收藏数',
    `share_count` INT DEFAULT 0 COMMENT '分享数',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-草稿，1-已发布，2-待审核，3-已下架',
    `published_time` DATETIME DEFAULT NULL COMMENT '发布时间',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_category_id` (`category_id`),
    KEY `idx_status` (`status`),
    KEY `idx_published_time` (`published_time`),
    KEY `idx_is_top` (`is_top`),
    KEY `idx_view_count` (`view_count`),
    KEY `idx_like_count` (`like_count`),
    FULLTEXT KEY `ft_title_content` (`title`, `summary`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章表';

-- ============================================
-- 6. 文章标签关联表 (t_article_tag)
-- 文章与标签的多对多关系
-- ============================================
DROP TABLE IF EXISTS `t_article_tag`;
CREATE TABLE `t_article_tag` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `article_id` BIGINT NOT NULL COMMENT '文章ID',
    `tag_id` BIGINT NOT NULL COMMENT '标签ID',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_article_tag` (`article_id`, `tag_id`),
    KEY `idx_tag_id` (`tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章标签关联表';

-- ============================================
-- 7. 文章话题关联表 (t_article_topic)
-- 文章与话题的多对多关系
-- ============================================
DROP TABLE IF EXISTS `t_article_topic`;
CREATE TABLE `t_article_topic` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `article_id` BIGINT NOT NULL COMMENT '文章ID',
    `topic_id` BIGINT NOT NULL COMMENT '话题ID',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_article_topic` (`article_id`, `topic_id`),
    KEY `idx_topic_id` (`topic_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章话题关联表';

-- ============================================
-- 8. 评论表 (t_comment)
-- 存储文章评论信息
-- ============================================
DROP TABLE IF EXISTS `t_comment`;
CREATE TABLE `t_comment` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '评论ID',
    `article_id` BIGINT NOT NULL COMMENT '文章ID',
    `user_id` BIGINT NOT NULL COMMENT '评论者ID',
    `parent_id` BIGINT DEFAULT 0 COMMENT '父评论ID，0表示顶级评论',
    `reply_user_id` BIGINT DEFAULT NULL COMMENT '回复的用户ID',
    `content` TEXT NOT NULL COMMENT '评论内容',
    `like_count` INT DEFAULT 0 COMMENT '点赞数',
    `reply_count` INT DEFAULT 0 COMMENT '回复数',
    `is_top` TINYINT DEFAULT 0 COMMENT '是否置顶：0-否，1-是',
    `is_author` TINYINT DEFAULT 0 COMMENT '是否作者评论：0-否，1-是',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-待审核，1-正常，2-已删除',
    `ip_address` VARCHAR(50) DEFAULT NULL COMMENT 'IP地址',
    `ip_location` VARCHAR(100) DEFAULT NULL COMMENT 'IP归属地',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    PRIMARY KEY (`id`),
    KEY `idx_article_id` (`article_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_parent_id` (`parent_id`),
    KEY `idx_created_time` (`created_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评论表';

-- ============================================
-- 9. 点赞表 (t_like)
-- 存储点赞信息（文章、评论）
-- ============================================
DROP TABLE IF EXISTS `t_like`;
CREATE TABLE `t_like` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '点赞ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `target_id` BIGINT NOT NULL COMMENT '目标ID（文章ID或评论ID）',
    `target_type` TINYINT NOT NULL COMMENT '目标类型：1-文章，2-评论',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_target` (`user_id`, `target_id`, `target_type`),
    KEY `idx_target` (`target_id`, `target_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='点赞表';

-- ============================================
-- 10. 收藏表 (t_collect)
-- 存储文章收藏信息
-- ============================================
DROP TABLE IF EXISTS `t_collect`;
CREATE TABLE `t_collect` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `article_id` BIGINT NOT NULL COMMENT '文章ID',
    `collection_id` BIGINT DEFAULT NULL COMMENT '收藏夹ID',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_article` (`user_id`, `article_id`),
    KEY `idx_article_id` (`article_id`),
    KEY `idx_collection_id` (`collection_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';

-- ============================================
-- 11. 收藏夹表 (t_collection)
-- 存储用户收藏夹信息
-- ============================================
DROP TABLE IF EXISTS `t_collection`;
CREATE TABLE `t_collection` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '收藏夹ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `name` VARCHAR(100) NOT NULL COMMENT '收藏夹名称',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '收藏夹描述',
    `cover` VARCHAR(500) DEFAULT NULL COMMENT '封面图片',
    `is_public` TINYINT DEFAULT 1 COMMENT '是否公开：0-私密，1-公开',
    `is_default` TINYINT DEFAULT 0 COMMENT '是否默认收藏夹：0-否，1-是',
    `article_count` INT DEFAULT 0 COMMENT '文章数量',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏夹表';

-- ============================================
-- 12. 关注表 (t_follow)
-- 存储用户关注关系
-- ============================================
DROP TABLE IF EXISTS `t_follow`;
CREATE TABLE `t_follow` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '关注ID',
    `follower_id` BIGINT NOT NULL COMMENT '关注者ID（粉丝）',
    `following_id` BIGINT NOT NULL COMMENT '被关注者ID',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_follow` (`follower_id`, `following_id`),
    KEY `idx_following_id` (`following_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='关注表';

-- ============================================
-- 13. 用户设置表 (t_user_setting)
-- 存储用户个性化设置
-- ============================================
DROP TABLE IF EXISTS `t_user_setting`;
CREATE TABLE `t_user_setting` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '设置ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `theme` VARCHAR(20) DEFAULT 'dark' COMMENT '主题：dark-深色，light-浅色，system-跟随系统',
    `language` VARCHAR(10) DEFAULT 'zh-CN' COMMENT '语言',
    `email_notify` TINYINT DEFAULT 1 COMMENT '邮件通知：0-关闭，1-开启',
    `comment_notify` TINYINT DEFAULT 1 COMMENT '评论通知：0-关闭，1-开启',
    `like_notify` TINYINT DEFAULT 1 COMMENT '点赞通知：0-关闭，1-开启',
    `follow_notify` TINYINT DEFAULT 1 COMMENT '关注通知：0-关闭，1-开启',
    `system_notify` TINYINT DEFAULT 1 COMMENT '系统通知：0-关闭，1-开启',
    `profile_visibility` TINYINT DEFAULT 1 COMMENT '主页可见性：1-公开，2-仅自己',
    `show_collection` TINYINT DEFAULT 1 COMMENT '展示收藏：0-隐藏，1-展示',
    `show_following` TINYINT DEFAULT 1 COMMENT '展示关注：0-隐藏，1-展示',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户设置表';

-- ============================================
-- 14. 浏览历史表 (t_view_history)
-- 存储用户浏览历史
-- ============================================
DROP TABLE IF EXISTS `t_view_history`;
CREATE TABLE `t_view_history` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '历史ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `article_id` BIGINT NOT NULL COMMENT '文章ID',
    `view_count` INT DEFAULT 1 COMMENT '浏览次数',
    `last_view_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '最后浏览时间',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_article` (`user_id`, `article_id`),
    KEY `idx_last_view_time` (`last_view_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='浏览历史表';

-- ============================================
-- 15. 分享记录表 (t_share)
-- 存储文章分享记录
-- ============================================
DROP TABLE IF EXISTS `t_share`;
CREATE TABLE `t_share` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分享ID',
    `user_id` BIGINT DEFAULT NULL COMMENT '用户ID（可为空，匿名分享）',
    `article_id` BIGINT NOT NULL COMMENT '文章ID',
    `platform` VARCHAR(50) DEFAULT NULL COMMENT '分享平台：wechat-微信，weibo-微博，qq-QQ，link-复制链接',
    `ip_address` VARCHAR(50) DEFAULT NULL COMMENT 'IP地址',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_article_id` (`article_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='分享记录表';

-- ============================================
-- 16. 通知消息表 (t_notification)
-- 存储系统通知和用户消息
-- ============================================
DROP TABLE IF EXISTS `t_notification`;
CREATE TABLE `t_notification` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '通知ID',
    `user_id` BIGINT NOT NULL COMMENT '接收者ID',
    `sender_id` BIGINT DEFAULT NULL COMMENT '发送者ID',
    `type` VARCHAR(50) NOT NULL COMMENT '通知类型：comment-评论，like-点赞，follow-关注，system-系统',
    `title` VARCHAR(200) DEFAULT NULL COMMENT '通知标题',
    `content` VARCHAR(500) DEFAULT NULL COMMENT '通知内容',
    `target_id` BIGINT DEFAULT NULL COMMENT '目标ID',
    `target_type` VARCHAR(50) DEFAULT NULL COMMENT '目标类型：article-文章，comment-评论',
    `is_read` TINYINT DEFAULT 0 COMMENT '是否已读：0-未读，1-已读',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_is_read` (`is_read`),
    KEY `idx_created_time` (`created_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知消息表';

-- ============================================
-- 17. 验证码表 (t_verification_code)
-- 存储短信/邮箱验证码
-- ============================================
DROP TABLE IF EXISTS `t_verification_code`;
CREATE TABLE `t_verification_code` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '验证码ID',
    `target` VARCHAR(100) NOT NULL COMMENT '目标（手机号或邮箱）',
    `code` VARCHAR(10) NOT NULL COMMENT '验证码',
    `type` TINYINT NOT NULL COMMENT '类型：1-注册，2-登录，3-找回密码，4-绑定手机/邮箱',
    `expire_time` DATETIME NOT NULL COMMENT '过期时间',
    `is_used` TINYINT DEFAULT 0 COMMENT '是否已使用：0-未使用，1-已使用',
    `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_target_type` (`target`, `type`),
    KEY `idx_expire_time` (`expire_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='验证码表';

-- ============================================
-- 初始化数据
-- ============================================

-- 初始化分类数据
INSERT INTO `t_category` (`name`, `slug`, `description`, `sort`) VALUES
('前端开发', 'frontend', '前端开发相关技术文章', 1),
('后端开发', 'backend', '后端开发相关技术文章', 2),
('移动开发', 'mobile', '移动端开发相关技术文章', 3),
('数据库', 'database', '数据库相关技术文章', 4),
('运维部署', 'devops', '运维和部署相关技术文章', 5),
('算法', 'algorithm', '算法和数据结构相关文章', 6),
('系统设计', 'system-design', '系统设计和架构相关文章', 7),
('面试经验', 'interview', '面试经验分享', 8);

-- 初始化标签数据
INSERT INTO `t_tag` (`name`, `slug`, `color`) VALUES
('Java', 'java', '#ED8936'),
('JavaScript', 'javascript', '#F7DF1E'),
('TypeScript', 'typescript', '#3178C6'),
('Python', 'python', '#3776AB'),
('Go', 'go', '#00ADD8'),
('Vue', 'vue', '#42B883'),
('React', 'react', '#61DAFB'),
('Spring', 'spring', '#6DB33F'),
('MySQL', 'mysql', '#4479A1'),
('Redis', 'redis', '#DC382D'),
('Docker', 'docker', '#2496ED'),
('Kubernetes', 'kubernetes', '#326CE5'),
('微服务', 'microservice', '#9333EA'),
('设计模式', 'design-pattern', '#EC4899'),
('LeetCode', 'leetcode', '#FFA116');

-- 初始化话题数据
INSERT INTO `t_topic` (`name`, `slug`, `description`, `is_hot`) VALUES
('Java面试', 'java-interview', 'Java相关面试题讨论', 1),
('前端面试', 'frontend-interview', '前端相关面试题讨论', 1),
('算法刷题', 'algorithm-practice', 'LeetCode等算法题讨论', 1),
('系统设计面试', 'system-design-interview', '系统设计面试题讨论', 0),
('数据库面试', 'database-interview', '数据库相关面试题讨论', 0);

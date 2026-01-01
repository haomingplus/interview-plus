package com.interviewplus.module.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interviewplus.module.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 用户Mapper接口
 * <p>
 * 继承BaseMapper，提供基础CRUD操作，
 * 同时定义自定义查询方法
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据用户名、邮箱或手机号查询用户
     * <p>
     * 用于登录时支持多种方式
     * </p>
     *
     * @param account 用户名/邮箱/手机号
     * @return 用户实体
     */
    @Select("SELECT * FROM t_user WHERE deleted = 0 AND (username = #{account} OR email = #{account} OR phone = #{account})")
    User findByUsernameOrEmailOrPhone(@Param("account") String account);

    /**
     * 检查用户名是否存在
     *
     * @param username 用户名
     * @return 存在的数量
     */
    @Select("SELECT COUNT(1) FROM t_user WHERE deleted = 0 AND username = #{username}")
    int countByUsername(@Param("username") String username);

    /**
     * 检查邮箱是否存在
     *
     * @param email 邮箱
     * @return 存在的数量
     */
    @Select("SELECT COUNT(1) FROM t_user WHERE deleted = 0 AND email = #{email}")
    int countByEmail(@Param("email") String email);

    /**
     * 检查手机号是否存在
     *
     * @param phone 手机号
     * @return 存在的数量
     */
    @Select("SELECT COUNT(1) FROM t_user WHERE deleted = 0 AND phone = #{phone}")
    int countByPhone(@Param("phone") String phone);

    /**
     * 更新用户最后登录信息
     *
     * @param userId 用户ID
     * @param ip     登录IP
     * @return 影响行数
     */
    @Update("UPDATE t_user SET last_login_time = NOW(), last_login_ip = #{ip} WHERE id = #{userId}")
    int updateLoginInfo(@Param("userId") Long userId, @Param("ip") String ip);

    /**
     * 增加用户文章数量
     *
     * @param userId 用户ID
     * @param delta  增量（可以为负数）
     * @return 影响行数
     */
    @Update("UPDATE t_user SET article_count = article_count + #{delta} WHERE id = #{userId}")
    int updateArticleCount(@Param("userId") Long userId, @Param("delta") int delta);

    /**
     * 增加用户粉丝数量
     *
     * @param userId 用户ID
     * @param delta  增量
     * @return 影响行数
     */
    @Update("UPDATE t_user SET follower_count = follower_count + #{delta} WHERE id = #{userId}")
    int updateFollowerCount(@Param("userId") Long userId, @Param("delta") int delta);

    /**
     * 增加用户关注数量
     *
     * @param userId 用户ID
     * @param delta  增量
     * @return 影响行数
     */
    @Update("UPDATE t_user SET following_count = following_count + #{delta} WHERE id = #{userId}")
    int updateFollowingCount(@Param("userId") Long userId, @Param("delta") int delta);

    /**
     * 增加用户获赞数量
     *
     * @param userId 用户ID
     * @param delta  增量
     * @return 影响行数
     */
    @Update("UPDATE t_user SET like_count = like_count + #{delta} WHERE id = #{userId}")
    int updateLikeCount(@Param("userId") Long userId, @Param("delta") int delta);
}

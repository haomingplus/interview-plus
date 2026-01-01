package com.interviewplus.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * JWT配置类
 * <p>
 * 配置JWT相关的参数
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {

    /**
     * JWT密钥
     */
    private String secret;

    /**
     * Token过期时间（毫秒）
     */
    private Long expiration;

    /**
     * Token前缀
     */
    private String tokenPrefix = "Bearer";

    /**
     * Header名称
     */
    private String header = "Authorization";

    /**
     * 刷新Token过期时间（毫秒）
     */
    private Long refreshExpiration;
}

package com.interviewplus.config;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 阿里云配置类
 * <p>
 * 配置阿里云OSS和短信服务
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "aliyun")
public class AliyunConfig {

    /**
     * OSS配置
     */
    private OssConfig oss = new OssConfig();

    /**
     * 短信配置
     */
    private SmsConfig sms = new SmsConfig();

    /**
     * OSS配置内部类
     */
    @Data
    public static class OssConfig {
        /**
         * OSS服务端点
         */
        private String endpoint;

        /**
         * 访问密钥ID
         */
        private String accessKeyId;

        /**
         * 访问密钥密码
         */
        private String accessKeySecret;

        /**
         * Bucket名称
         */
        private String bucketName;

        /**
         * 访问域名
         */
        private String domain;
    }

    /**
     * 短信配置内部类
     */
    @Data
    public static class SmsConfig {
        /**
         * 访问密钥ID
         */
        private String accessKeyId;

        /**
         * 访问密钥密码
         */
        private String accessKeySecret;

        /**
         * 短信签名
         */
        private String signName;

        /**
         * 短信模板代码
         */
        private String templateCode;
    }

    /**
     * 创建OSS客户端Bean
     *
     * @return OSS客户端实例
     */
    @Bean
    public OSS ossClient() {
        return new OSSClientBuilder().build(
                oss.getEndpoint(),
                oss.getAccessKeyId(),
                oss.getAccessKeySecret()
        );
    }
}

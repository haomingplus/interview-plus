package com.interviewplus.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Knife4j/OpenAPI配置类
 * <p>
 * 配置API文档的基本信息和安全认证
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Configuration
public class Knife4jConfig {

    /**
     * 配置OpenAPI基本信息
     *
     * @return OpenAPI实例
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                // 配置API基本信息
                .info(new Info()
                        .title("Interview Plus 技术面试题网站 API")
                        .description("技术面试题分享与学习平台后端接口文档")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Interview Plus Team")
                                .email("support@interviewplus.com")
                                .url("https://interviewplus.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                // 配置安全认证
                .schemaRequirement("Bearer Token", new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")
                        .name("Authorization")
                        .description("请在下方输入JWT Token"))
                // 添加全局安全要求
                .addSecurityItem(new SecurityRequirement().addList("Bearer Token"));
    }
}

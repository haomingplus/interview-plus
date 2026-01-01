package com.interviewplus.security.config;

import com.interviewplus.security.filter.JwtAuthenticationFilter;
import com.interviewplus.security.handler.CustomAccessDeniedHandler;
import com.interviewplus.security.handler.CustomAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security配置类
 * <p>
 * 配置安全策略、认证过滤器、权限控制等
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    /**
     * JWT认证过滤器
     */
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * 自定义认证入口点（处理401错误）
     */
    private final CustomAuthenticationEntryPoint authenticationEntryPoint;

    /**
     * 自定义访问拒绝处理器（处理403错误）
     */
    private final CustomAccessDeniedHandler accessDeniedHandler;

    /**
     * 配置密码编码器
     * <p>
     * 使用BCrypt算法加密密码
     * </p>
     *
     * @return BCrypt密码编码器
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 配置认证管理器
     *
     * @param authenticationConfiguration 认证配置
     * @return 认证管理器
     * @throws Exception 配置异常
     */
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * 配置安全过滤链
     *
     * @param http HttpSecurity配置
     * @return 安全过滤链
     * @throws Exception 配置异常
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 禁用CSRF（因为使用JWT，不需要CSRF保护）
                .csrf(AbstractHttpConfigurer::disable)

                // 禁用表单登录
                .formLogin(AbstractHttpConfigurer::disable)

                // 禁用HTTP Basic认证
                .httpBasic(AbstractHttpConfigurer::disable)

                // 设置会话管理为无状态
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 配置异常处理
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(authenticationEntryPoint)
                        .accessDeniedHandler(accessDeniedHandler))

                // 配置请求授权
                .authorizeHttpRequests(auth -> auth
                        // 允许所有OPTIONS请求（CORS预检请求）
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // 允许访问的公共资源
                        .requestMatchers(
                                // 静态资源
                                "/",
                                "/favicon.ico",
                                "/static/**",
                                "/assets/**",
                                // API文档
                                "/doc.html",
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/swagger-resources/**",
                                "/v3/api-docs/**",
                                "/webjars/**",
                                // 错误页面
                                "/error"
                        ).permitAll()

                        // 允许访问的公共API
                        .requestMatchers(
                                // 用户认证相关
                                "/auth/login",
                                "/auth/register",
                                "/auth/send-code",
                                "/auth/reset-password",
                                "/auth/refresh-token",
                                // 文章公共接口
                                "/articles",
                                "/articles/{id}",
                                "/articles/search",
                                // 分类和标签
                                "/categories/**",
                                "/tags/**",
                                "/topics/**",
                                // 用户公开信息
                                "/users/{id}/profile"
                        ).permitAll()

                        // 其他所有请求需要认证
                        .anyRequest().authenticated())

                // 添加JWT过滤器
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}

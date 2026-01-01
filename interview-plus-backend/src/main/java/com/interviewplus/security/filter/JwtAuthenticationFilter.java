package com.interviewplus.security.filter;

import com.interviewplus.config.JwtConfig;
import com.interviewplus.security.service.CustomUserDetailsService;
import com.interviewplus.security.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * JWT认证过滤器
 * <p>
 * 从请求头中提取JWT Token，验证并设置认证信息
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final JwtConfig jwtConfig;
    private final CustomUserDetailsService userDetailsService;

    /**
     * 执行过滤逻辑
     *
     * @param request     HTTP请求
     * @param response    HTTP响应
     * @param filterChain 过滤链
     * @throws ServletException Servlet异常
     * @throws IOException      IO异常
     */
    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException {

        try {
            // 从请求头中提取JWT Token
            String token = extractToken(request);

            // 如果Token存在且有效
            if (StringUtils.hasText(token) && jwtUtils.validateToken(token)) {
                // 从Token中提取用户名
                String username = jwtUtils.extractUsername(token);

                // 如果用户名存在且当前没有认证信息
                if (StringUtils.hasText(username) &&
                        SecurityContextHolder.getContext().getAuthentication() == null) {

                    // 加载用户详情
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                    // 验证Token是否有效
                    if (jwtUtils.validateToken(token, userDetails.getUsername())) {
                        // 创建认证令牌
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails,
                                        null,
                                        userDetails.getAuthorities()
                                );

                        // 设置请求详情
                        authToken.setDetails(
                                new WebAuthenticationDetailsSource().buildDetails(request)
                        );

                        // 将认证信息设置到安全上下文中
                        SecurityContextHolder.getContext().setAuthentication(authToken);

                        log.debug("用户 {} 认证成功", username);
                    }
                }
            }
        } catch (Exception e) {
            log.error("JWT认证失败: {}", e.getMessage());
            // 清除安全上下文
            SecurityContextHolder.clearContext();
        }

        // 继续执行过滤链
        filterChain.doFilter(request, response);
    }

    /**
     * 从请求头中提取JWT Token
     *
     * @param request HTTP请求
     * @return JWT Token字符串（不含Bearer前缀），如果不存在则返回null
     */
    private String extractToken(HttpServletRequest request) {
        String bearerToken = request.getHeader(jwtConfig.getHeader());

        if (StringUtils.hasText(bearerToken) &&
                bearerToken.startsWith(jwtConfig.getTokenPrefix() + " ")) {
            return bearerToken.substring(jwtConfig.getTokenPrefix().length() + 1);
        }

        return null;
    }
}

package com.interviewplus.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.interviewplus.common.result.Result;
import com.interviewplus.common.result.ResultCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * 自定义认证入口点
 * <p>
 * 处理未认证（401）的请求，返回JSON格式的错误响应
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;

    /**
     * 处理认证异常
     *
     * @param request       HTTP请求
     * @param response      HTTP响应
     * @param authException 认证异常
     * @throws IOException IO异常
     */
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {

        log.warn("认证失败: URI={}, Message={}", request.getRequestURI(), authException.getMessage());

        // 设置响应状态码
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        // 设置响应内容类型
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        // 设置字符编码
        response.setCharacterEncoding("UTF-8");

        // 构建错误响应
        Result<Void> result = Result.failed(ResultCode.UNAUTHORIZED);

        // 写入响应体
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}

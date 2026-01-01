package com.interviewplus.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.interviewplus.common.result.Result;
import com.interviewplus.common.result.ResultCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * 自定义访问拒绝处理器
 * <p>
 * 处理权限不足（403）的请求，返回JSON格式的错误响应
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    /**
     * 处理访问拒绝异常
     *
     * @param request               HTTP请求
     * @param response              HTTP响应
     * @param accessDeniedException 访问拒绝异常
     * @throws IOException IO异常
     */
    @Override
    public void handle(HttpServletRequest request,
                       HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {

        log.warn("访问被拒绝: URI={}, Message={}", request.getRequestURI(), accessDeniedException.getMessage());

        // 设置响应状态码
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        // 设置响应内容类型
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        // 设置字符编码
        response.setCharacterEncoding("UTF-8");

        // 构建错误响应
        Result<Void> result = Result.failed(ResultCode.FORBIDDEN);

        // 写入响应体
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}

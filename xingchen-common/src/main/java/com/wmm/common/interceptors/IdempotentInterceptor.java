package com.wmm.common.interceptors;

import cn.hutool.core.util.StrUtil;
import com.wmm.common.exception.BizIllegalException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class IdempotentInterceptor implements HandlerInterceptor {

    private static final Map<String, Long> TOKEN_MAP = new ConcurrentHashMap<>();

    private static final long TOKEN_TIMEOUT = 5 * 60 * 1000;

    private static final String TOKEN_HEADER = "idempotent-token";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String method = request.getMethod();
        if (!"POST".equalsIgnoreCase(method)
                && !"PUT".equalsIgnoreCase(method)
                && !"DELETE".equalsIgnoreCase(method)) {
            return true;
        }

        String token = request.getHeader(TOKEN_HEADER);
        if (StrUtil.isBlank(token)) {
            throw new BizIllegalException("请勿重复提交");
        }

        Long timestamp = TOKEN_MAP.remove(token);
        if (timestamp == null) {
            throw new BizIllegalException("请勿重复提交");
        }

        if (System.currentTimeMillis() - timestamp > TOKEN_TIMEOUT) {
            throw new BizIllegalException("令牌已过期，请刷新页面重试");
        }

        log.debug("幂等性校验通过，token: {}", token);
        return true;
    }

    public static void putToken(String token) {
        TOKEN_MAP.put(token, System.currentTimeMillis());
    }
}
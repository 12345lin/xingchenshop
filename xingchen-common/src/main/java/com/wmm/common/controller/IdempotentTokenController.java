package com.wmm.common.controller;

import cn.hutool.core.util.IdUtil;
import com.wmm.common.domain.R;
import com.wmm.common.interceptors.IdempotentInterceptor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.DispatcherServlet;

@RestController
@ConditionalOnClass(DispatcherServlet.class)
public class IdempotentTokenController {

    @GetMapping("/idempotent/token")
    public R<String> getToken() {
        String token = IdUtil.fastSimpleUUID();
        IdempotentInterceptor.putToken(token);
        return R.ok(token);
    }
}
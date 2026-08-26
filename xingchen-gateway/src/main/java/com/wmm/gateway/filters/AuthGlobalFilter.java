package com.wmm.gateway.filters;

import com.wmm.gateway.config.AuthProperties;
import com.wmm.gateway.utils.JwtTool;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthGlobalFilter implements GlobalFilter , Ordered {

    private final AuthProperties authProperties;

    private final JwtTool jwtTool;

    private final AntPathMatcher antPathMatcher;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //1.获取用户信息request
        ServerHttpRequest request = exchange.getRequest();
        //2.判断是否需要拦截
        String path = request.getPath().toString();
        if (isExclude(path)) {
            return chain.filter(exchange);
        }
        //3.获取token
       String token = null;
        List<String> headers = request.getHeaders().get("authorization");
        if(headers != null && !headers.isEmpty()){
            token = headers.get(0);
        }
        //4.校验并解析
        Long userId = null;
        try {
            userId = jwtTool.parseToken(token);
        } catch (Exception e) {
            //拦截401错误
            ServerHttpResponse response = exchange.getResponse();
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            Mono<Void> voidMono = response.setComplete();
            return voidMono;
        }
        //TODO5.传递用户信息
        String userInfo = userId.toString();
        ServerWebExchange build = exchange.mutate()
                .request(builder -> {
                    builder.header("user-info", userInfo);
                })
                .build();
        return chain.filter(build);
    }

    private boolean isExclude(String path) {
        for (String s : authProperties.getExcludePaths()) {
           if(antPathMatcher.match(s,path)){
               return true;
           }
        }
        return false;
    }

    @Override
    public int getOrder() {
        return 0;
    }
}

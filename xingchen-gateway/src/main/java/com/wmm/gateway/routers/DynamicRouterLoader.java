package com.wmm.gateway.routers;


import cn.hutool.json.JSONUtil;
import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.listener.Listener;
import com.alibaba.nacos.api.exception.NacosException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionWriter;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import jakarta.annotation.PostConstruct;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

@Component
@Slf4j
@RequiredArgsConstructor
public class DynamicRouterLoader {
    private final NacosConfigManager nacosConfigManager;
    
    private final String dateId = "gateway-routers.json";
    private final String group = "DEFAULT_GROUP";

    private final RouteDefinitionWriter routeDefinitionWriter;

    private final Set<String> routeIds = new HashSet<>();

    @PostConstruct
    public void initRouterConfigListener() throws NacosException {
        //1.项目启动时，先拉取一次配置，并且添加配置监听器
        String configInfo = nacosConfigManager.getConfigService()
                .getConfigAndSignListener(dateId, group, 5000, new Listener() {
                    @Override
                    public Executor getExecutor() {
                        return null;
                    }

                    @Override
                    public void receiveConfigInfo(String s) {
                        //2.监听到配置变更时，更新路由规则
                        updateConfigInfo(s);
                    }
                });
        //3.第一次读取到数据，也要更新到路由规则中
        updateConfigInfo(configInfo);
       }

       public void updateConfigInfo(String configInfo) {
        log.debug("监听到路由配置变更，更新路由规则：{}", configInfo);
        //1.解析配置信息，转为RouteDefinition对象
           List<RouteDefinition> routerDefinitions = JSONUtil.toList(configInfo, RouteDefinition.class);
           //2.删除旧的路由规则
           routeIds.forEach(routeId ->
                   routeDefinitionWriter.delete(Mono.just(routeId)).subscribe());
           routeIds.clear();

           //2.更新路由规则
           routerDefinitions.forEach(routeDefinition -> {
               //更新路由表
               routeDefinitionWriter.save(Mono.just(routeDefinition)).subscribe();
               //记录路由id
               routeIds.add(routeDefinition.getId());
           });
       }
    }
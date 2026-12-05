package com.hieu.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class RouteConfig {

    public RouterFunction<ServerResponse> authRoutes() {
        return null;
    }
}

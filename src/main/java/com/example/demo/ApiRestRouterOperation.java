package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;
import com.example.demo.dto.Status;

@Configuration
public class ApiRestRouterOperation {

    @Bean
    public RouterFunction<ServerResponse> routeHello() {
        return RouterFunctions.route()
                .GET("/api/v1/operation/hello", request ->
                        ServerResponse.ok().bodyValue(Status.builder().message("Hello, Router World!").build()))
                .build();
    }
    
}

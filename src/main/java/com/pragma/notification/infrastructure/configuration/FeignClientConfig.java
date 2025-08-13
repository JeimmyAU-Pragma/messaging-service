package com.pragma.notification.infrastructure.configuration;

import feign.RequestInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import static com.pragma.notification.infrastructure.util.InfrastructureConstants.AUTH_HEADER;
import static com.pragma.notification.infrastructure.util.InfrastructureConstants.TOKEN_PREFIX;


@Configuration
@RequiredArgsConstructor
public class FeignClientConfig {


    @Bean
    public RequestInterceptor requestInterceptor() {
        return template -> {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getCredentials() instanceof String token) {
                template.header( AUTH_HEADER, TOKEN_PREFIX + token);
            }
        };
    }
}
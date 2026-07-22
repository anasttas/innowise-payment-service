package com.kharlamova.payment_service.config;

import com.kharlamova.payment_service.security.UserPrincipal;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {
    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();

        restTemplate.getInterceptors().add((request, body, execution) -> {
            Authentication authentication =
                    SecurityContextHolder.getContext().getAuthentication();

            if (authentication != null
                    && authentication.getPrincipal() instanceof UserPrincipal principal) {

                request.getHeaders().add("X-User-Id",
                        principal.getUserId().toString());

                request.getHeaders().add("X-User-Role",
                        principal.getRole());
            }

            return execution.execute(request, body);
        });

        return restTemplate;
    }
}

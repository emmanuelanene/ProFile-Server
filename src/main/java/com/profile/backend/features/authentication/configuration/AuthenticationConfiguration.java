package com.profile.backend.features.authentication.configuration;

import com.profile.backend.features.authentication.filter.AuthenticationFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthenticationConfiguration {

    @Bean
    public FilterRegistrationBean<AuthenticationFilter> customAuthenticationFilter(AuthenticationFilter filter) {
        FilterRegistrationBean<AuthenticationFilter> registeredBean = new FilterRegistrationBean<>();

        registeredBean.setFilter(filter);

        registeredBean.addUrlPatterns("/api/*");

        return registeredBean;
    }
}
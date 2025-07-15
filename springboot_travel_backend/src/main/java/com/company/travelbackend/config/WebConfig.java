package com.company.travelbackend.config;

import com.company.travelbackend.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

/**
 * @author William
 * @date 2025/6/23 22:44
 * @Description: SpringMVC WEB配置
 */

@Configuration
public class WebConfig extends WebMvcConfigurerAdapter {

    @Autowired
    private TokenInterceptor tokenInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor)
                // 拦截所有请求
                .addPathPatterns("/**")
                // 排除请求
                .excludePathPatterns("/file/**", "/video/**", "/img/**", "/login", "/common/**", "/user/setUserAvatar/**"
                        , "/user/getEmailReg/**", "/user/forgetPassword/**", "/user/saveUser/**");
    }
}

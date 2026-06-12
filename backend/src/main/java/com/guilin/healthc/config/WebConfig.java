package com.guilin.healthc.config;

import com.guilin.healthc.interceptor.LoginInterceptor;
import com.guilin.healthc.interceptor.TokenInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 添加拦截器
        registry.addInterceptor(new TokenInterceptor())
                .addPathPatterns("/**").order(10) // 拦截所有请求路径
                .excludePathPatterns("/login", "/register"); // 排除某些路径

        registry.addInterceptor(new LoginInterceptor()).addPathPatterns("/**") // 拦截所有请求路径
                .excludePathPatterns("/login", "/register","/listHospital","/getHospitalById/{hpId}","/listSetmeal/{type}","/getSetmealById/{smId}").order(20); // 排除某些路径
    }
}

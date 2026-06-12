package com.guilin.healthc.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.guilin.healthc.domain.Users;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.exception.BusinessExceptionEnum;
import com.guilin.healthc.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        System.out.println("进入登录拦截器。。。。。。。。。。。。。。。。");

        //看有没有user，没有的话，告诉前端：请先登录   有的话：先比对合法不，合法放行
        Users user=(Users)request.getAttribute("user");
        System.out.println("url:"+request.getRequestURI()+",user:"+user);
        if(user==null){
            //返回一个json格式的ApiResponse
            ResponseResult responseResult=new ResponseResult(BusinessExceptionEnum.NOT_LOGIN);

            response.getWriter().println(responseResult.toJSONString());
            return false;
        }

        return true;
    }
}
package com.guilin.healthc.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.guilin.healthc.domain.Users;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.exception.BusinessExceptionEnum;
import com.guilin.healthc.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("进入 JWT拦截器。。。。。。。。。。");
        //解析
        String token=request.getHeader("token");

        if(token!=null){
            System.out.println("开始解析JWT。。。。。。。。。。。。。。。");
            try{
                // Claims claims= Jwts.parser().setSigningKey("123456-----").parseClaimsJws(token).getBody();  //获取数据;
                if(JwtUtil.checkToken(token)){
                  //  Users user=(Users)JwtUtil.getClaims(token).get("currentUser");
                   Jwts.parser().setSigningKey(JwtUtil.SECRET).parseClaimsJws(token).getBody().get("currentUser");

                   // Users user=new ObjectMapper().readValue((String)Jwts.parser().setSigningKey(JwtUtil.SECRET).parseClaimsJws(token).getBody().get("currentUser")),Users.class);

                    Claims claims= (Claims) JwtUtil.getClaims(token);

                    Users user=new ObjectMapper().readValue((String)claims.get("currentUser"), Users.class);


                    request.setAttribute("user",user);
                }


            }catch (Exception e){
                //捕获过期异常
                e.printStackTrace();
                System.out.println("异常信息JWT拦截器输出："+e.getStackTrace());
                //返回一个json格式的ApiResponse
                ResponseResult responseResult=new ResponseResult(BusinessExceptionEnum.NOT_LOGIN);

                response.getWriter().println(responseResult.toJSONString());
                return false;
            }
        }
        return true;
    }
}

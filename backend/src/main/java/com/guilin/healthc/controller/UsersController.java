package com.guilin.healthc.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.guilin.healthc.domain.Users;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.mapper.UsersMapper;
import com.guilin.healthc.service.UsersServiceIfac;
import com.guilin.healthc.util.JwtUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

//@CrossOrigin
//restful风格：接口返回是json格式数据
@RestController
public class UsersController {

//    @Autowired
//    UsersMapper usersMapper;             不可以
    @Autowired
    UsersServiceIfac usersService;

    //处理登录请求的方法
    @PostMapping("/login") //url：http://localhost:8080/login
    public ResponseResult login(@RequestBody Users users, HttpServletResponse response)throws Exception{       //@RequestBody==>  json数据转换为java对象

        //后端也要校验，那么代码怎么写？1.校验代码写在controller中还是service中  2.还要进行非空校验，格式校验吗？


        ResponseResult<Users> result = usersService.login(users);

        if(result.getCode()==200){
            //返回token给用户
            // 2. 构造要放到 Token 里的信息
            Map<String, Object> claims = new HashMap<>();
            claims.put("currentUser", new ObjectMapper().writeValueAsString(result.getData()));


            // 3. 生成 Token
            String token = JwtUtil.createToken(claims);

            //4.把token放在响应头上传给前端用户
            response.setHeader("token",token);
        }



        return result;  // 响应体

    }

    /* 登录方法 version 1.0
    //处理登录请求的方法
    @PostMapping("/login") //url：http://localhost:8080/login
    public Users login(@RequestBody Users users){       //@RequestBody==>  json数据转换为java对象
        System.out.println("users:"+users.getUserId()+","+users.getPassword());
        //思路：controller--service---mapper接口---访问数据库---查询users表----看用户是否存在----存在登录ok/不存在登录失败
      // Users u_result=usersMapper.selectByUserIdAndPassword(users);
       // System.out.println("result:"+u_result.getRealName());
        //调用service
       Users u=usersService.login(users);
        return u;

    }

    */


    @RequestMapping("/hello/{userId}")
    public String hello(@PathVariable("userId") String userId){
        return "Hello, ";//+usersMapper.selectByPrimaryKey(userId).getRealName();
    }
}

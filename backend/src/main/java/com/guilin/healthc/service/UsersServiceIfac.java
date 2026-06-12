package com.guilin.healthc.service;

import com.guilin.healthc.domain.Users;
import com.guilin.healthc.dto.ResponseResult;

public interface UsersServiceIfac {
    //定义处理登录请求的方法
    ResponseResult<Users> login(Users user);
}

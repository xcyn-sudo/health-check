package com.guilin.healthc.service;

import com.guilin.healthc.domain.Users;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.exception.BusinessException;
import com.guilin.healthc.exception.BusinessExceptionEnum;
import com.guilin.healthc.mapper.UsersMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersService implements UsersServiceIfac {

    @Autowired
    UsersMapper usersMapper;

    //定义处理登录请求的方法
   /* @Override
    public Users login(Users user){
        return usersMapper.selectByUserIdAndPassword(user);
    }*/

    @Override
    public ResponseResult<Users> login(Users user) {
        ResponseResult<Users> responseResult=null;
        //1.非空校验 你们自己补起来
        if(user.getUserId()==null || user.getPassword()==null||"".equals(user.getPassword())||"".equals(user.getUserId())){
            throw new BusinessException(BusinessExceptionEnum.PHONE_PASSWORD_IS_NULL);
        }
        //2.格式校验 你们自己补起来
        //3.调用mapper查询数据库
       Users u_result=usersMapper.selectByPrimaryKey(user.getUserId());  //因为要反馈手机号尚未注册的提示信息，所以调用该方法
        if(u_result==null) {
            //提示：手机号尚未注册  提示code：10001
        //    responseResult=new ResponseResult<>(BusinessExceptionEnum.PHONE_NOT_REGISTER);
//            responseResult.setMessage(BusinessExceptionEnum.PHONE_NOT_REGISTER.getExceptionMessage());
//            responseResult.setCode(BusinessExceptionEnum.PHONE_NOT_REGISTER.getExceptionCode());
         //   return responseResult;
            throw new BusinessException(BusinessExceptionEnum.PHONE_NOT_REGISTER);
        }
        if(!u_result.getPassword().equals(user.getPassword())) {
            //提示：密码错误   提示code：10002
        //    responseResult=new ResponseResult<>(BusinessExceptionEnum.PASSWORD_IS_WRONG);
//            responseResult.setMessage(BusinessExceptionEnum.PASSWORD_IS_WRONG.getExceptionMessage());
//            responseResult.setCode(BusinessExceptionEnum.PASSWORD_IS_WRONG.getExceptionCode());
          //  return responseResult;
            throw new BusinessException(BusinessExceptionEnum.PASSWORD_IS_WRONG);
        }
        //提示：登录成功  提示code：200
        responseResult=ResponseResult.success();
        responseResult.setData(u_result); //这里需要装载用户本人数据给前端

//        responseResult.setMessage("操作成功");
//        responseResult.setCode(200);
        return responseResult;
    }


    /**

     object A(){  b()  return; }



     object B(){  c()  return; }


     object C(){  ....  return responseResult; }




     *
     */

}

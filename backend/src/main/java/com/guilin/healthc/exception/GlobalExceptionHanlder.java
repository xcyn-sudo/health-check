package com.guilin.healthc.exception;

import com.guilin.healthc.dto.ResponseResult;
import org.apache.coyote.Response;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice   //全局异常处理器
public class GlobalExceptionHanlder {


    //捕获的异常：1.业务异常  2.非业务异常   3.系统异常
    //这些异常：我们都要处理（捕获）  都要优雅地通知前端  我们后端日志打印或者邮件告知异常情况
   // @ResponseBody
    @ExceptionHandler(value = BusinessException.class)
    public ResponseResult handlerTijianAppException(BusinessException e){
        //去到企业里，这里需要日志输出到文件，或者邮箱通知，我们这里是控制台打印堆栈信息
        System.out.println("业务异常提示信息："+e.getExceptionMessage());
        e.printStackTrace();

        //通知前端
        return ResponseResult.error(e);

    }

    /*

    try(){

    }catch(e1){

    }catch(e2){

    }


     */

   // @ResponseBody
    @ExceptionHandler(value = Exception.class)
    public ResponseResult handlerException(Exception e){

        e.printStackTrace();

        //通知前端,这个是兜底的通知
        return new ResponseResult(BusinessExceptionEnum.SYSTEM_ERROR);

    }



}

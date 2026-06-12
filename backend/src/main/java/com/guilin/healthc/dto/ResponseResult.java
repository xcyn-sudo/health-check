package com.guilin.healthc.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.guilin.healthc.exception.BusinessException;
import com.guilin.healthc.exception.BusinessExceptionEnum;

//统一响应的数据类型
public class ResponseResult<T> {

    private Integer code;  //响应状态码
    private String message;  //响应的提示信息
    private T data;  //响应的业务数据

    private static final Integer SUCCESS_CODE=200;
    private static final String  SUCCESS_MESSAGE="success";

    public ResponseResult(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public ResponseResult(BusinessExceptionEnum businessExceptionEnum) {
        this.code = businessExceptionEnum.getExceptionCode();
        this.message = businessExceptionEnum.getExceptionMessage();
    }

    //这个方法会经常调用，因为service中很多业务方法都是返回操作成功
    public static ResponseResult success(){
        ResponseResult responseResult=new ResponseResult();
        responseResult.code=SUCCESS_CODE;
        responseResult.message=SUCCESS_MESSAGE;
        return responseResult;
    }

    //我们如何根据一种异常构造返回给前端的响应对象？
    public static ResponseResult error(BusinessException e){
        ResponseResult responseResult=new ResponseResult();
        responseResult.code=e.getExceptionCode();
        responseResult.message=e.getExceptionMessage();
        return responseResult;
    }

    public String toJSONString(){
        String jsonStr=null;
        try{
            jsonStr=new ObjectMapper().writeValueAsString(this);
        }catch (Exception e){
            e.printStackTrace();
        }
        return jsonStr;
    }

    public ResponseResult() {}

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}

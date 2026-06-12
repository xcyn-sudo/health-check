package com.guilin.healthc.exception;

/**
 * 类似一个APP的使用手册，枚举所有出错的情况
 */
public enum BusinessExceptionEnum {

    PHONE_NOT_REGISTER(10001,"手机号尚未注册"),
    PASSWORD_IS_WRONG(10002,"密码错误"),
    SYSTEM_ERROR(10003,"系统错误"),
    PHONE_PASSWORD_IS_NULL(10004,"手机号或者密码为空"),
    ALREADY_APPOINTMENT(10005,"当天已经有预约"),
    NOT_LOGIN(10006,"您还未登录");

    private final int exceptionCode;
    private final String exceptionMessage;

    private BusinessExceptionEnum(int exceptionCode, String exceptionMessage) {
        this.exceptionCode = exceptionCode;
        this.exceptionMessage = exceptionMessage;
    }

    public int getExceptionCode() {
        return exceptionCode;
    }

    //不要set方法

    public String getExceptionMessage() {
        return exceptionMessage;
    }


}

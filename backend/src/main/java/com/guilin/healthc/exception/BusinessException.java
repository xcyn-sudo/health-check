package com.guilin.healthc.exception;

/**
 * 定义我们体检APP专属地异常类型
 *
 * 这个异常如果代码抛出地话，调用者不需要手动catch
 */
public class BusinessException extends RuntimeException{

    private Integer exceptionCode;
    private String exceptionMessage;

    public BusinessException(Integer exceptionCode, String exceptionMessage) {
        this.exceptionCode = exceptionCode;
        this.exceptionMessage = exceptionMessage;
    }

    public BusinessException(BusinessExceptionEnum exceptionEnum) {
        this.exceptionCode = exceptionEnum.getExceptionCode();
        this.exceptionMessage = exceptionEnum.getExceptionMessage();
    }

    public String getExceptionMessage() {
        return exceptionMessage;
    }

    public void setExceptionMessage(String exceptionMessage) {
        this.exceptionMessage = exceptionMessage;
    }

    public Integer getExceptionCode() {
        return exceptionCode;
    }

    public void setExceptionCode(Integer exceptionCode) {
        this.exceptionCode = exceptionCode;
    }
}

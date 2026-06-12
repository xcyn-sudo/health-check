package com.guilin.healthc.dto;
//日历响应对象
public class CalendarResponseDto {

    private String ymd;  //年月日字符串
    private Integer remainder;  //余号数量
    //剧透一下：余号数量的获取比较曲折，通过当天总号数-已经预约号数计算得出
    private Integer total;  //总号数
    private Integer appointmentNumber;  //已经预约号数

    public CalendarResponseDto(String ymd) {
        this.ymd = ymd;
    }

    public CalendarResponseDto() {

    }

    public String getYmd() {
        return ymd;
    }

    public void setYmd(String ymd) {
        this.ymd = ymd;
    }

    public Integer getRemainder() {
        return remainder;
    }

    public void setRemainder(Integer remainder) {
        this.remainder = remainder;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getAppointmentNumber() {
        return appointmentNumber;
    }

    public void setAppointmentNumber(Integer appointmentNumber) {
        this.appointmentNumber = appointmentNumber;
    }
}

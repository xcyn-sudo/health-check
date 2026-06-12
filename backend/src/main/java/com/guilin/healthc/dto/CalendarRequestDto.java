package com.guilin.healthc.dto;
//封装前端传给后端接口的请求参数的对象
public class CalendarRequestDto {

    private Integer hpId;
    private Integer year;
    private Integer month;

    public Integer getHpId() {
        return hpId;
    }

    public void setHpId(Integer hpId) {
        this.hpId = hpId;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }
}

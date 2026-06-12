package com.guilin.healthc.dto;

/**
 * 用来封装查询sql语句时的参数
 */
public class OrdersMapperDto {

    private Integer hpId;
    private String date;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Integer getHpId() {
        return hpId;
    }

    public void setHpId(Integer hpId) {
        this.hpId = hpId;
    }
}

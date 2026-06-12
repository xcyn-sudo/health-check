package com.guilin.healthc.dto;

import com.guilin.healthc.domain.Checkitem;

import java.util.List;

public class SetmealDto {

    private Integer smId;

    private String name;

    private Integer type;

    private Integer price;

    private List<Checkitem> checkitemList;

    public List<Checkitem> getCheckitemList() {
        return checkitemList;
    }

    public void setCheckitemList(List<Checkitem> checkitemList) {
        this.checkitemList = checkitemList;
    }

    public Integer getSmId() {
        return smId;
    }

    public void setSmId(Integer smId) {
        this.smId = smId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}

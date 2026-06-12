package com.guilin.healthc.controller;

import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.service.SetmealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SetmealController {
    @Autowired
    SetmealService setmealService;


    @RequestMapping("/listSetmeal/{type}")
    public ResponseResult listSetmeal(@PathVariable("type") Integer type){
       /* if(type==null){
            //可以抛出参数异常  最终看需求文档怎么说
        }*/
        return setmealService.listSetmeal(type);

    }

    @RequestMapping("/getSetmealById/{smId}")
    public ResponseResult loadSetmeal(@PathVariable("smId") Integer smId){
        return setmealService.getSetmealById(smId);
    }
}

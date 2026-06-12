package com.guilin.healthc.service;

import com.guilin.healthc.dto.ResponseResult;

public interface SetmealServiceIfac {
    //返回套餐列表，根据类型返回，返回的时候把套餐关联的检查项一起返回
    /*
    两种方式：
    一种跨表查询一次搞定
    select * from t1,t2,t3,t4 where c1  and c2 and c3

    一种查询多次，查询多张表,先查套餐表，再查检查项表就行了
    setmeal  setmealdetailed checkitem
     */
    ResponseResult listSetmeal(int type);

    ResponseResult getSetmealById(int smId);
}

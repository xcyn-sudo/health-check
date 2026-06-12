package com.guilin.healthc.service;

import com.guilin.healthc.domain.Checkitem;
import com.guilin.healthc.domain.Setmeal;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.dto.SetmealDto;
import com.guilin.healthc.mapper.CheckitemMapper;
import com.guilin.healthc.mapper.SetmealMapper;
import com.guilin.healthc.mapper.SetmealdetailedMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class SetmealService implements SetmealServiceIfac {
    @Autowired
    SetmealMapper setmealMapper;

    @Autowired
    CheckitemMapper checkitemMapper;
    @Autowired
    private SetmealdetailedMapper setmealdetailedMapper;

    //返回套餐列表，根据类型返回，返回的时候把套餐关联的检查项一起返回
    /*
    两种方式：
    一种跨表查询一次搞定
    select * from t1,t2,t3,t4 where c1  and c2 and c3

    一种查询多次，查询多张表,先查套餐表，再查检查项表就行了
    setmeal  setmealdetailed checkitem
     */
    @Override
    public ResponseResult listSetmeal(int type){

        List<SetmealDto> setmealList=setmealMapper.selectByType(type);

        for(SetmealDto setmealDto:setmealList){

           List<Checkitem> checkitemList=checkitemMapper.selectBySmId(setmealDto.getSmId());

           setmealDto.setCheckitemList(checkitemList);
        }

        ResponseResult result=ResponseResult.success();
        result.setData(setmealList);

        return result;
    }

    @Override
    public ResponseResult getSetmealById(int smId){
        ResponseResult result=ResponseResult.success();
        result.setData(setmealMapper.selectByPrimaryKey(smId));

        return result;
    }
}



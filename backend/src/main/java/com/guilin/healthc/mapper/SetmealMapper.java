package com.guilin.healthc.mapper;

import com.guilin.healthc.domain.Setmeal;
import com.guilin.healthc.dto.SetmealDto;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SetmealMapper {
    int deleteByPrimaryKey(Integer smId);

    int insert(Setmeal record);

    int insertSelective(Setmeal record);

    Setmeal selectByPrimaryKey(Integer smId);

    int updateByPrimaryKeySelective(Setmeal record);

    int updateByPrimaryKey(Setmeal record);

    @Select("select smId, name, type, price from setmeal where type=#{type}")
    List<SetmealDto> selectByType(@Param("type") Integer type);
}
package com.guilin.healthc.mapper;

import com.guilin.healthc.domain.Checkitem;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CheckitemMapper {
    int deleteByPrimaryKey(Integer ciId);

    int insert(Checkitem record);

    int insertSelective(Checkitem record);

    Checkitem selectByPrimaryKey(Integer ciId);

    int updateByPrimaryKeySelective(Checkitem record);

    int updateByPrimaryKey(Checkitem record);

    //selectBySmId(setmealDto.getSmId());

    @Select("select c.ciId, c.ciName, c.ciContent, c.meaning, c.remarks " +
            "from setmealdetailed smd,checkitem c " +
            "where c.ciId=smd.ciId and smd.smId=#{smId}")
    List<Checkitem> selectBySmId(@Param("smId")Integer smId);
}
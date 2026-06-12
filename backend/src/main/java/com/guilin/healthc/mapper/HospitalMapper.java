package com.guilin.healthc.mapper;

import com.guilin.healthc.domain.Hospital;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface HospitalMapper {
    int deleteByPrimaryKey(Integer hpId);

    int insert(Hospital record);

    int insertSelective(Hospital record);

    Hospital selectByPrimaryKey(Integer hpId);

    int updateByPrimaryKeySelective(Hospital record);

    int updateByPrimaryKeyWithBLOBs(Hospital record);

    int updateByPrimaryKey(Hospital record);

    //返回医院列表数据
    @Select("select hpId,name,telephone,address,businessHours,deadline,rule,picture,state from hospital where state=1")
    List<Hospital> selectAll();

    @Select("select hpId,name,telephone,address,businessHours,deadline,rule,picture,state from hospital where hpId=#{hospitalId}")
    Hospital selectByHospitalId(@Param("hospitalId") Integer hospitalId);
}

/*
int deleteByPrimaryKey(Integer hpId);

int insert(Hospital record);

int insertSelective(Hospital record);

Hospital selectByPrimaryKey(Integer hpId);

@Select("select hpId,name,telephone,address,businessHours,deadline,rule,picture,state from hospital where hpId=#{hospitalId}")
Hospital selectByHospitalId(@Param("hospitalId") Integer hospitalId);

int updateByPrimaryKeySelective(Hospital record);

int updateByPrimaryKeyWithBLOBs(Hospital record);

int updateByPrimaryKey(Hospital record);

//返回医院列表数据
@Select("select hpId,name,telephone,address,businessHours,deadline,rule,picture,state from hospital where state=1")
List<Hospital> selectAll();*/

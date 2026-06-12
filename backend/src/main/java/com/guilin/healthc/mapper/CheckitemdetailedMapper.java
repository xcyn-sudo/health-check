package com.guilin.healthc.mapper;

import com.guilin.healthc.domain.Checkitemdetailed;

public interface CheckitemdetailedMapper {
    int deleteByPrimaryKey(Integer cdId);

    int insert(Checkitemdetailed record);

    int insertSelective(Checkitemdetailed record);

    Checkitemdetailed selectByPrimaryKey(Integer cdId);

    int updateByPrimaryKeySelective(Checkitemdetailed record);

    int updateByPrimaryKey(Checkitemdetailed record);
}
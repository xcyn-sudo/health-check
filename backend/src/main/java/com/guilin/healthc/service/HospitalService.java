package com.guilin.healthc.service;

import com.guilin.healthc.domain.Hospital;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.mapper.HospitalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HospitalService implements HospitalServiceIfac {
    @Autowired
    HospitalMapper hospitalMapper;

    @Override
    public ResponseResult listHospitals() {
        ResponseResult responseResult=ResponseResult.success();
        responseResult.setData(hospitalMapper.selectAll());
        return responseResult;
    }

    public ResponseResult getHospitalById(Integer hpId) {
        ResponseResult responseResult=ResponseResult.success();
        responseResult.setData(hospitalMapper.selectByHospitalId(hpId));
        return responseResult;
    }
}

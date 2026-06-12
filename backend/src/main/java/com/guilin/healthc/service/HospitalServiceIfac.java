package com.guilin.healthc.service;

import com.guilin.healthc.dto.ResponseResult;

public interface HospitalServiceIfac {
    ResponseResult listHospitals();

    public ResponseResult getHospitalById(Integer hpId);
}

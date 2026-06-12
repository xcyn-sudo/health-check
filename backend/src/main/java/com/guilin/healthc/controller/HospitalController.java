package com.guilin.healthc.controller;

import com.guilin.healthc.domain.Hospital;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.service.HospitalService;
import com.guilin.healthc.service.HospitalServiceIfac;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HospitalController {

    @Autowired
    HospitalServiceIfac hospitalService;

    //接口：请求医院列表数据
    @RequestMapping("/listHospital")
    public ResponseResult getHospital() {

        return hospitalService.listHospitals();

    }

    @RequestMapping("/getHospitalById/{hpId}")
    public ResponseResult loadHospital(@PathVariable("hpId") Integer hpId){
        return hospitalService.getHospitalById(hpId);
    }

}

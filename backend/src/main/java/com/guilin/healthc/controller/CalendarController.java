package com.guilin.healthc.controller;

import com.guilin.healthc.dto.CalendarRequestDto;
import com.guilin.healthc.dto.CalendarResponseDto;
import com.guilin.healthc.dto.OrdersMapperDto;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.mapper.OrdersMapper;
import com.guilin.healthc.service.CalendarService;
import com.guilin.healthc.service.CalendarServiceIfac;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * 日历控制器
 */
@RestController
public class CalendarController {

    @Autowired
    CalendarServiceIfac calendarServiceIfac;

    //生成预约日历数据
    @RequestMapping("/getCalendar")
    public ResponseResult getCalendar(@RequestBody CalendarRequestDto requestDto) {
       return calendarServiceIfac.listAppointmentCalendar(requestDto);
    }
}

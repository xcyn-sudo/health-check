package com.guilin.healthc.service;

import com.guilin.healthc.dto.CalendarRequestDto;
import com.guilin.healthc.dto.CalendarResponseDto;
import com.guilin.healthc.dto.ResponseResult;

import java.util.List;

public interface CalendarServiceIfac {
    //生成预约日历
    ResponseResult listAppointmentCalendar(CalendarRequestDto dto);
}

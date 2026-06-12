package com.guilin.healthc.service;

import com.guilin.healthc.dto.CalendarRequestDto;
import com.guilin.healthc.dto.CalendarResponseDto;
import com.guilin.healthc.dto.OrdersMapperDto;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.mapper.HospitalMapper;
import com.guilin.healthc.mapper.OrdersMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Service
public class CalendarService implements CalendarServiceIfac {

    @Autowired
    OrdersMapper ordersMapper;

    @Autowired
    HospitalMapper hospitalMapper;

    //生成预约日历
    @Override
    public ResponseResult listAppointmentCalendar(CalendarRequestDto dto) {
        //获取预约日期列表
        List<CalendarResponseDto> calendarList30 = getCalendarList30(dto.getHpId());
        System.out.println("未来30天日历：---------------------------------------------");
        for (CalendarResponseDto calendar : calendarList30){
            System.out.println(calendar.getYmd());
        }
        //获取当前日历（当前日历中只有ymd属性，total、existing、remainder需要从calendarList30获取）
        List<CalendarResponseDto> currentCalendarList = getCurrentCalendarList(dto.getYear(),dto.getMonth());
        System.out.println("万年历：---------------------------------------------");
        for (CalendarResponseDto calendar : currentCalendarList){
            System.out.println(calendar.getYmd());
        }

        System.out.println("结束========================================================");

        //给当前日历填充total、existing、remainder属性
        for(CalendarResponseDto current : currentCalendarList) {
            for(CalendarResponseDto calendar : calendarList30) {
                if(current.getYmd()!=null) {
                    if(current.getYmd().equals(calendar.getYmd())) {
                        current.setTotal(calendar.getTotal());
                        current.setAppointmentNumber(calendar.getAppointmentNumber());
                        current.setRemainder(calendar.getRemainder());
                    }
                }
            }
        }
        ResponseResult responseResult=ResponseResult.success();
        responseResult.setData(currentCalendarList);
        return responseResult;
    }




    //三个方法：

    /*

    1.获取万年历的方法
    2026年6月：  31个数据
    0  1  2  3  4  5  6.。。。。。。 30

    2.未来30天的日历数据
                      6 7  8 9.。。。。。。。1  2  3  4  5  （不但有日期，还有余号数量）

    3.把上面的两个集合数据合并到一起：生成最终前端需要的数据
        0  1  2  3  4  5  6.。。。。。。 30  （只有日期）
                          6 .。。。。。。30  （不但有日期，还有余号数量）
     */

    public static void main(String[] args) {
        List<CalendarResponseDto> calendarResponseDtoList=new CalendarService().getCurrentCalendarList(2026,7);
        for (CalendarResponseDto calendarResponseDto : calendarResponseDtoList) {
            System.out.println(calendarResponseDto.getYmd()+"--"+calendarResponseDto.getRemainder());
        }
    }

    //获取30天预约日期列表
    private List<CalendarResponseDto> getCalendarList30(Integer hpId){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();

        //做一个临时集合，作为去Orders表中查询的参数
        List<OrdersMapperDto> parameList = new ArrayList<>();
        for(int i=0;i<30;i++) {
            OrdersMapperDto dto = new OrdersMapperDto();
            calendar.add(Calendar.DATE, 1); //计算1天后的时间
            dto.setDate(sdf.format(calendar.getTime()));
            dto.setHpId(hpId);
            parameList.add(dto);
        }

        //根据parameList参数，查询30天预约日期中，每一天的已预约人数
        //查询结果CalendarResponseDto中只有两个属性：ymd、existing，还有两个属性需要填充：total、remainder
        List<CalendarResponseDto> calendarList30 = ordersMapper.selectAppointmentsNumber(parameList);

        //根据医院编号，获取预约规则，就能获取每天最多预约人数
        String[] strArr = hospitalMapper.selectByHospitalId(hpId).getRule().split(",");


        //继续填充calendarList30返回值中的total、remainder属性
        for(CalendarResponseDto cd : calendarList30) {
            //将预约日期转换为Calendar对象
            try {
                calendar.setTime(sdf.parse(cd.getYmd()));
            } catch (ParseException e) {
                e.printStackTrace();
            }
            //通过Calendar对象的get方法获取某天为星期几，就可以通过预约规则数组获取某天的总预约人数
            int total = Integer.parseInt(strArr[calendar.get(Calendar.DAY_OF_WEEK)-1]);
            //填充total属性
            cd.setTotal(total);
            //填充remainder属性
            cd.setRemainder(total-cd.getAppointmentNumber());
        }

        return calendarList30;
    }


    //获取当前年和当前月的日历
    private List<CalendarResponseDto> getCurrentCalendarList(Integer year, Integer month){
        List<CalendarResponseDto> currentCalendar = new ArrayList<>();

        //做万年历
        boolean isRun = false;
        if((year%4==0&&year%100!=0) || (year%400==0)) {
            isRun = true;
        }
        //计算从1900-01-01到现在的天数
        int totalDays = 0;
        for(int i=1900;i<year;i++) {
            if((i%4==0&&i%100!=0) || (i%400==0)) {
                totalDays += 366;
            }else {
                totalDays += 365;
            }
        }
        int beforeDays = 0;
        int currentDays = 0;
        for(int j=1;j<=month;j++) {
            switch(j) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    currentDays = 31;
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    currentDays = 30;
                    break;
                case 2:
                    if(isRun) {
                        currentDays = 29;
                    }else {
                        currentDays = 28;
                    }
                    break;
            }
            if(j<month) {
                beforeDays += currentDays;
            }
        }
        totalDays += beforeDays;
        int firstDayOfMonth = totalDays%7 + 1;
        if(firstDayOfMonth == 7) {
            firstDayOfMonth = 0;
        }
        for(int k=0;k<firstDayOfMonth;k++) {
            currentCalendar.add(new CalendarResponseDto());
        }
        for(int i=1;i<=currentDays;i++) {
            String m = month<10?"0"+month:month+"";
            String d = i<10?"0"+i:i+"";
            currentCalendar.add(new CalendarResponseDto(year+"-"+m+"-"+d));
        }
        return currentCalendar;
    }

}

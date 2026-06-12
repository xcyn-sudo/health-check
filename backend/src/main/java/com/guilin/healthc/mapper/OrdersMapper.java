package com.guilin.healthc.mapper;

import com.guilin.healthc.domain.Orders;
import com.guilin.healthc.dto.CalendarResponseDto;
import com.guilin.healthc.dto.OrdersDto;
import com.guilin.healthc.dto.OrdersMapperDto;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface OrdersMapper {
    int deleteByPrimaryKey(Integer orderId);

    int insert(Orders record);

    int insertSelective(Orders record);

    Orders selectByPrimaryKey(Integer orderId);

    int updateByPrimaryKeySelective(Orders record);

    int updateByPrimaryKey(Orders record);

    //selectByUserIdAndOrderDate(order);
    @Select("select orderId, orderDate, userId, hpId, smId, state from orders where userId=#{userId} and orderDate=#{orderDate} and state!=0")
    Orders selectByUserIdAndOrderDate(Orders orders);

    //selectByUserId(userId);
    @Select("select orderId, orderDate, userId, hpId, smId, state from orders where userId=#{userId} and state!=0")
    List<OrdersDto> selectByUserId(@Param("userId") String userId);

   // updateOrderState(orderId,0);
    @Update("update orders set state=#{state} where orderId=#{orderId}")
    int updateOrderState(Integer orderId, Integer state);

    List<CalendarResponseDto> selectAppointmentsNumber(List<OrdersMapperDto> ordersMapperDtoList);
}
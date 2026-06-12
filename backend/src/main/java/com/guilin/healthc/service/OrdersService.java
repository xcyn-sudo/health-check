package com.guilin.healthc.service;

import com.guilin.healthc.domain.Orders;
import com.guilin.healthc.domain.Setmeal;
import com.guilin.healthc.dto.OrdersDto;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.exception.BusinessException;
import com.guilin.healthc.exception.BusinessExceptionEnum;
import com.guilin.healthc.mapper.OrdersMapper;
import com.guilin.healthc.mapper.SetmealMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService implements OrdersServiceIfac {
    @Autowired
    OrdersMapper ordersMapper;

    @Autowired
    SetmealMapper setmealMapper;

    @Override
    public ResponseResult createOrder(Orders order){
        ResponseResult result = new ResponseResult();
        //一定要做订单全字段的非空校验，必须做
        //直接创建成功
      /*  if(当天没有预约){


        }*/

        ordersMapper.insert(order);

        result.setCode(ResponseResult.success().getCode());
        result.setMessage(ResponseResult.success().getMessage());

        return result;
    }

    public ResponseResult validateOrderDate(Orders order){

        Orders orders=ordersMapper.selectByUserIdAndOrderDate(order);

        if(orders==null){
            return ResponseResult.success();
        }else{
            //抛出异常就可以了
            throw new BusinessException(BusinessExceptionEnum.ALREADY_APPOINTMENT);
        }

    }

    public ResponseResult listOrdersByUserId(String  userId){
        List<OrdersDto> ordersList=ordersMapper.selectByUserId(userId);

        for(OrdersDto ordersDto:ordersList){

           Setmeal setmeal=setmealMapper.selectByPrimaryKey(ordersDto.getSmId());

           ordersDto.setSetmeal(setmeal);
        }

        return new ResponseResult(ResponseResult.success().getCode(), ResponseResult.success().getMessage(), ordersList);
    }

    //取消订单的操作
    public ResponseResult cancelOrder(Integer orderId){

        ordersMapper.updateOrderState(orderId,0);

        return ResponseResult.success();

    }
}

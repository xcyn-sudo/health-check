package com.guilin.healthc.service;

import com.guilin.healthc.domain.Orders;
import com.guilin.healthc.dto.ResponseResult;

public interface OrdersServiceIfac {
    ResponseResult createOrder(Orders order);

    public ResponseResult validateOrderDate(Orders order);

    public ResponseResult listOrdersByUserId(String  userId);
}

package com.guilin.healthc.controller;

import com.guilin.healthc.domain.Orders;
import com.guilin.healthc.dto.ResponseResult;
import com.guilin.healthc.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 订单接口
 */
@RestController
public class OrdersController {
    @Autowired
    OrdersService ordersService;

    /**
     * 保存订单数据
     */
   // @RequestMapping
    @PostMapping("/createOrder")  // Restful
    public ResponseResult createOrder(@RequestBody Orders orders){
      //  ResponseResult result = new ResponseResult();
        //带大家把基本功能做出来，如果考虑异常，你们去写处理异常的代码：  抛出异常就行了
        //判断用户是否登录
        /*





         */
        return ordersService.createOrder(orders);
    }

    //校验订单日期
    @PostMapping("/validateOrderDate")
    public ResponseResult validateOrderDate(@RequestBody Orders orders){
//判断用户是否登录
        /*





         */
        return ordersService.validateOrderDate(orders);
    }

    //查询用户所有订单
    @GetMapping("/listOrdersByUserId/{userId}")
    public ResponseResult listOrdersByUserId(@PathVariable("userId") String userId){
        //判断用户是否登录
        /*





         */
        return ordersService.listOrdersByUserId(userId);
    }

    //取消订单
    @GetMapping("/cancelOrder/{orderId}")
    public ResponseResult cancelOrder(@PathVariable("orderId") Integer orderId){
//判断用户是否登录
        /*





         */

        return ordersService.cancelOrder(orderId);

    }

}

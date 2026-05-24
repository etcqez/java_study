package org.example.springcloud.controller;

import org.example.springcloud.entity.Order;
import org.example.springcloud.entity.Result;
import org.example.springcloud.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
public class OrderController {

    @Resource
    private OrderService orderService;

    //这里没有用RequestBody，就不要用json
    //如果前端是以表单形式提交，则不需要使用RequestBody，才会对对象参数封装，同时保证http的请求头的content-type是对应
    @GetMapping("/order/save")
    public Result save(Order order) {
        orderService.save(order);
        return Result.success("订单创建成功", null);
    }
}

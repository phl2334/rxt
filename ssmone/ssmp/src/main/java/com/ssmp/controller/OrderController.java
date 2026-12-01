package com.ssmp.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ssmp.bean.Order;
import com.ssmp.bean.Result;
import com.ssmp.bean.User;
import com.ssmp.service.OrderService;
import com.ssmp.service.UserService;
import com.ssmp.util.BcryptUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("order")
public class OrderController {

    @Autowired
    private OrderService orderService;


    // 根据id查询
    @GetMapping("/{id}")
    public Result getById(@PathVariable("id") Long id) {
        return Result.success(orderService.getById(id));
    }

    // 查询全部
    @GetMapping("/list")
    public Result listAll() {
        return Result.success(orderService.list());
    }

    @GetMapping("/query/")
    public Result query1() {
       Result r =  query("");
        return r ;
    }

    // 条件查询：根据内容关键字查询商品
    @GetMapping("/query/{key}")
    public Result query(@PathVariable(value = "key",required = false) String content) {
        System.out.println("content:"+ content);
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Order::getContent,content) ;
        return Result.success(orderService.list(wrapper));
    }
}
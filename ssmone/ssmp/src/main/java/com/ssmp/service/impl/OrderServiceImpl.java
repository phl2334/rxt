 package com.ssmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ssmp.bean.Order;
import com.ssmp.mapper.OrderMapper;
import com.ssmp.service.OrderService;
import org.springframework.stereotype.Service;

 @Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper,Order> implements OrderService {

}
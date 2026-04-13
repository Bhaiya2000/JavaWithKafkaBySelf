package com.kafkajava.order_service.services;


import com.kafkajava.order_service.models.OrderDetail;
import com.kafkajava.order_service.repositories.OrderRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
public class OrderService {


    private OrderRepositories orderRepositories;


    @Autowired
    public OrderService(OrderRepositories orderRepositories) {
        this.orderRepositories = orderRepositories;
    }


    public OrderDetail createOrder(){

        OrderDetail orderDetail =  new OrderDetail();

        orderDetail.setEmail("anandku.shuklasatna@gmail.com");
        orderDetail.setUserPhone("8358826624");
        orderDetail.setUserId("abcwfgrh");
        orderDetail.setCourseId(UUID.randomUUID().toString());

        return orderRepositories.save(orderDetail);
    }
}
package com.kafkajava.order_service.controllers;

import com.kafkajava.order_service.models.OrderDetail;
import com.kafkajava.order_service.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {


    @Autowired
    private StreamBridge streamBridge;

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createOrder(){
        OrderDetail orderDetail = this.orderService.createOrder();
        orderCreatedNotification(orderDetail);
        return  ResponseEntity.ok("Order created");
    }

//    @PostMapping("/create")
//    public OrderDetail createOrder(){
//        orderCreatedNotification(OrderDetail);
//        return orderService.createOrder();
//    }


    private void orderCreatedNotification(OrderDetail orderDetail) {
        // logic to send notification to notification service
     boolean send =   streamBridge.send("orderCreatedEvent-out-0",orderDetail);
        if(send){
            System.out.println("Order success event is successfully send to notification service");
        }else{
            System.out.println("Event fail");
        }
    }
}

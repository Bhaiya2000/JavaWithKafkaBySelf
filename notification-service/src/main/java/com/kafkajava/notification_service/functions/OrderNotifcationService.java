package com.kafkajava.notification_service.functions;


import com.kafkajava.notification_service.dto.OrderDetail;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class OrderNotifcationService {

    @Bean
    public Function<OrderDetail,String> orderEventReceiver(){
        return (orderDetail ->{
            System.out.println("Sending notification");
            logicToSendEmailAndMessageToUser(orderDetail.getEmail(), orderDetail.getUserPhone());
            return "order notification sent to user";
        });
    }
    private void logicToSendEmailAndMessageToUser(String email,String phoneNumber){
        System.out.println("Sending email to email "+email);
        System.out.println("Sending sms to this user phone number"+phoneNumber);
        System.out.println("Notification send to user");
        System.out.println("------------------");
    }
}

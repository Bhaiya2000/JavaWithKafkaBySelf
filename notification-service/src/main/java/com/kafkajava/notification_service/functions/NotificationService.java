package com.kafkajava.notification_service.functions;
import com.kafkajava.notification_service.dto.OrderInformation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class NotificationService {

    @Bean
    public Supplier<String> testing(){
        return () -> "This is testing";
    }


    @Bean
    public Function<String,String> testing1(){
        return (message) -> "Hello Anand you are using Function " + message;
    }


    @Bean
    public Function<OrderInformation,String> orderNotification(){
        // logic to send notification
        return orderInformation -> {
            sendNotification(orderInformation);
            System.out.println(orderInformation.getUserEmailId()+
                    " "+orderInformation.getUserPhone()
                    +" "+orderInformation.getPrice()
                    +" "+orderInformation.getCreateDate());
            return orderInformation.getOrderId();
        };
    }

    private void sendNotification(OrderInformation orderInformation) {
        System.out.println("Notification send to customer .....");
    }

}

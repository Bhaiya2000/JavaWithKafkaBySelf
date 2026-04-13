package com.kafkajava.notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderInformation {
    private String orderId;
    private String userId;
    private Date createDate;
    private String price;
    private String userEmailId;
    private String userPhone;
}

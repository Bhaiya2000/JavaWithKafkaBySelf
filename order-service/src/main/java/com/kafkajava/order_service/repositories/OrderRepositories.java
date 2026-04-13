package com.kafkajava.order_service.repositories;

import com.kafkajava.order_service.models.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepositories extends JpaRepository<OrderDetail,String> {

}

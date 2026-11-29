package com.abhishek.module12.order_service.repository;

import com.abhishek.module12.order_service.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersRepository extends JpaRepository<Orders, Long> {
}

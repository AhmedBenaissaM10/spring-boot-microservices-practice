package com.ahmed.orderservice;

import org.hibernate.audit.DefaultChangelog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}

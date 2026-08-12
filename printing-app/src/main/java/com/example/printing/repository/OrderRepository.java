package com.example.printing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.printing.model.Order;
import com.example.printing.model.User;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
	List<Order> findByUser(User user);
	List<Order> findByUserOrderByIdDesc(User user);
	
	@Query("SELECT o FROM Order o ORDER BY o.id DESC")
	List<Order> findAllOrdersOrderByIdDesc();
}
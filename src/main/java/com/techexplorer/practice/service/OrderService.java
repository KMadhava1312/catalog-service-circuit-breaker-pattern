package com.techexplorer.practice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techexplorer.practice.dto.Order;
import com.techexplorer.practice.repository.OrderRepository;

@Service
public class OrderService {

	private final OrderRepository orderRepository;

	public OrderService(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	// Get all orders
	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}

	// Get order by ID
	public Order getOrderById(Long id) {
		return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found: " + id));
	}

	// Get orders by category
	public List<Order> getOrdersByCategory(String category) {
		return orderRepository.findByCategoryIgnoreCase(category);
	}

	// Save order
	public Order saveOrder(Order order) {
		return orderRepository.save(order);
	}

	// Delete order
	public void deleteOrder(Long id) {
		orderRepository.deleteById(id);
	}
}

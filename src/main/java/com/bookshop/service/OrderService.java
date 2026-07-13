
package com.bookshop.service;

import com.bookshop.model.Order;
import com.bookshop.model.User;
import com.bookshop.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order placeOrder(User user, double totalAmount) {
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalAmount);
        order.setStatus("pending");
        order.setOrderedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public List<Order> getOrdersByUser(int userId) {
        return orderRepository.findByUserUserId(userId);
    }

    public Order getOrderById(int id) {
        return orderRepository.findById(id).orElse(null);
    }
}
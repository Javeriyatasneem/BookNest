
package com.bookshop.controller;

import com.bookshop.model.Order;
import com.bookshop.model.User;
import com.bookshop.service.OrderService;
import com.bookshop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @PostMapping("/place")
    public Order placeOrder(@RequestParam int userId,
                            @RequestParam double totalAmount) {
        User user = userService.getUserById(userId);
        return orderService.placeOrder(user, totalAmount);
    }

    @GetMapping("/{userId}")
    public List<Order> getOrders(@PathVariable int userId) {
        return orderService.getOrdersByUser(userId);
    }

    @GetMapping("/detail/{orderId}")
    public Order getOrderById(@PathVariable int orderId) {
        return orderService.getOrderById(orderId);
    }
}
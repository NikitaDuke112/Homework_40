package com.duke.service;

import com.duke.model.Order;

import java.util.List;

public interface OrderService {
    Order findById(long id);

    List<Order> getOrders();

    void addOrder(Order order);
}

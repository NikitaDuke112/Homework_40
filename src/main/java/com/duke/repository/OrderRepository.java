package com.duke.repository;

import com.duke.model.Order;

import java.util.List;

public interface OrderRepository {
    Order findById(long id);

    List<Order> getOrders();

    void addOrder(Order order);
}

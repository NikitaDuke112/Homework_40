package com.duke.repository;

import com.duke.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final ArrayList<Order> orders;

    public OrderRepositoryImpl(ArrayList<Order> orders) {
        this.orders = orders;
    }

    @Override
    public Order findById(long id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }

        return null;
    }

    @Override
    public List<Order> getOrders() {
        return orders;
    }

    @Override
    public void addOrder(Order order) {
        Objects.requireNonNull(order, "Order cannot be null");
        orders.add(order);
    }
}

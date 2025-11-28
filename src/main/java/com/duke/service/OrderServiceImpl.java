package com.duke.service;

import com.duke.model.Order;
import com.duke.repository.OrderRepository;
import com.duke.repository.OrderRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    OrderRepository orderRepository = new OrderRepositoryImpl(new ArrayList<>());

    @Override
    public Order findById(long id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> getOrders() {
        return orderRepository.getOrders();
    }

    @Override
    public void addOrder(Order order) {
        orderRepository.addOrder(order);
    }
}

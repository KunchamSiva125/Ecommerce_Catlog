package com.ecommerce.dao;

import com.ecommerce.model.Order;
import java.util.List;

public interface OrderDAO {
    void placeOrder(Order order);
    List<Order> getOrdersByUserId(int userId);
    void cancelOrder(int orderId);
}

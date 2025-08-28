package com.mpt.journal.service;

import com.mpt.journal.model.OrdersModel;

import java.time.LocalDate;
import java.util.List;

public interface OrdersService {
    List<OrdersModel> findAllOrders();
    OrdersModel findOrderById(int id);
    OrdersModel addOrder(OrdersModel order);
    OrdersModel updateOrder(OrdersModel order);
    void deleteOrder(int id);
    List<OrdersModel> findOrdersByDateOfAcceptance(LocalDate dateOfAcceptance);
    List<OrdersModel> findOrdersByDateOfCompletion(LocalDate dateOfCompletion);
    List<OrdersModel> findOrdersByCarId(int carId);
    List<OrdersModel> findOrdersByUserId(int userId);
}
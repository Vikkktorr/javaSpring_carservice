
package com.mpt.journal.service;

import com.mpt.journal.model.OrdersModel;
import com.mpt.journal.repository.OrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrdersServiceImpl implements OrdersService {

    private final OrdersRepository ordersRepository;

    @Autowired
    public OrdersServiceImpl(OrdersRepository ordersRepository) {
        this.ordersRepository = ordersRepository;
    }

    public List<OrdersModel> findAllOrders() {
        return ordersRepository.findAll();
    }

    public OrdersModel findOrderById(int id) {
        return ordersRepository.findById(id).orElse(null);
    }

    public OrdersModel addOrder(OrdersModel order) {
        return ordersRepository.save(order);
    }

    public OrdersModel updateOrder(OrdersModel order) {
        return ordersRepository.save(order);
    }

    public void deleteOrder(int id) {
        ordersRepository.deleteById(id);
    }

    public List<OrdersModel> findOrdersByDateOfAcceptance(LocalDate dateOfAcceptance) {
        return ordersRepository.findByDateOfAcceptance(dateOfAcceptance);
    }

    public List<OrdersModel> findOrdersByDateOfCompletion(LocalDate dateOfCompletion) {
        return ordersRepository.findByDateOfCompletion(dateOfCompletion);
    }

    public List<OrdersModel> findOrdersByCarId(int carId) {
        return ordersRepository.findByCarId(carId);
    }

    public List<OrdersModel> findOrdersByUserId(int userId) {
        return ordersRepository.findByUserId(userId);
    }
}

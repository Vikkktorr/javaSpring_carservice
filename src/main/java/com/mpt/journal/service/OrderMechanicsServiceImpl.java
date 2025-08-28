package com.mpt.journal.service;

import com.mpt.journal.model.OrderMechanicsModel;
import com.mpt.journal.repository.OrderMechanicsRepository;
import com.mpt.journal.service.OrderMechanicsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderMechanicsServiceImpl implements OrderMechanicsService {

    private final OrderMechanicsRepository repository;

    @Autowired
    public OrderMechanicsServiceImpl(OrderMechanicsRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<OrderMechanicsModel> findAll() {
        return repository.findAll();
    }

    @Override
    public OrderMechanicsModel findById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public OrderMechanicsModel save(OrderMechanicsModel orderMechanic) {
        return repository.save(orderMechanic);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }

    @Override
    public List<OrderMechanicsModel> findByOrderId(int orderId) {
        return repository.findByOrderId(orderId);
    }

    @Override
    public List<OrderMechanicsModel> findByMechanicId(int mechanicId) {
        return repository.findByMechanicId(mechanicId);
    }
}
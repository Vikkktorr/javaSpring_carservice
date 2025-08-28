package com.mpt.journal.service;

import com.mpt.journal.model.OrderAutopartsModel;
import com.mpt.journal.repository.OrderAutopartsRepository;
import com.mpt.journal.service.OrderAutopartsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderAutopartsServiceImpl implements OrderAutopartsService {

    private final OrderAutopartsRepository repository;

    @Autowired
    public OrderAutopartsServiceImpl(OrderAutopartsRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<OrderAutopartsModel> findAll() {
        return repository.findAll();
    }

    @Override
    public OrderAutopartsModel findById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public OrderAutopartsModel save(OrderAutopartsModel orderAutopart) {
        return repository.save(orderAutopart);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }

    @Override
    public List<OrderAutopartsModel> findByOrderId(int orderId) {
        return repository.findByOrderId(orderId);
    }

    @Override
    public List<OrderAutopartsModel> findByAutopartId(int autopartId) {
        return repository.findByAutopartId(autopartId);
    }
}
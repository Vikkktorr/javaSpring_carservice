package com.mpt.journal.service;

import com.mpt.journal.model.OrderWorksModel;
import com.mpt.journal.repository.OrderWorksRepository;
import com.mpt.journal.service.OrderWorksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderWorksServiceImpl implements OrderWorksService {

    private final OrderWorksRepository repository;

    @Autowired
    public OrderWorksServiceImpl(OrderWorksRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<OrderWorksModel> findAll() {
        return repository.findAll();
    }

    @Override
    public OrderWorksModel findById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public OrderWorksModel save(OrderWorksModel orderWork) {
        return repository.save(orderWork);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }

    @Override
    public List<OrderWorksModel> findByOrderId(int orderId) {
        return repository.findByOrderId(orderId);
    }

    @Override
    public List<OrderWorksModel> findByWorkId(int workId) {
        return repository.findByWorkId(workId);
    }
}
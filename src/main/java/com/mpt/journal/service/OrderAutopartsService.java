package com.mpt.journal.service;

import com.mpt.journal.model.OrderAutopartsModel;
import java.util.List;

public interface OrderAutopartsService {
    List<OrderAutopartsModel> findAll();
    OrderAutopartsModel findById(int id);
    OrderAutopartsModel save(OrderAutopartsModel orderAutopart);
    void deleteById(int id);
    List<OrderAutopartsModel> findByOrderId(int orderId);
    List<OrderAutopartsModel> findByAutopartId(int autopartId);
}
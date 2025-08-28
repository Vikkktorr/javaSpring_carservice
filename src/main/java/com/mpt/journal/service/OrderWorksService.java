package com.mpt.journal.service;

import com.mpt.journal.model.OrderWorksModel;
import java.util.List;

public interface OrderWorksService {
    List<OrderWorksModel> findAll();
    OrderWorksModel findById(int id);
    OrderWorksModel save(OrderWorksModel orderWork);
    void deleteById(int id);
    List<OrderWorksModel> findByOrderId(int orderId);
    List<OrderWorksModel> findByWorkId(int workId);
}
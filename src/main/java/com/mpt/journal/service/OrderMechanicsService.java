package com.mpt.journal.service;

import com.mpt.journal.model.OrderMechanicsModel;
import java.util.List;

public interface OrderMechanicsService {
    List<OrderMechanicsModel> findAll();
    OrderMechanicsModel findById(int id);
    OrderMechanicsModel save(OrderMechanicsModel orderMechanic);
    void deleteById(int id);
    List<OrderMechanicsModel> findByOrderId(int orderId);
    List<OrderMechanicsModel> findByMechanicId(int mechanicId);
}
package com.mpt.journal.repository;

import com.mpt.journal.model.OrderMechanicsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderMechanicsRepository extends JpaRepository<OrderMechanicsModel, Integer> {
    List<OrderMechanicsModel> findByOrderId(int orderId);
    List<OrderMechanicsModel> findByMechanicId(int mechanicId);

}
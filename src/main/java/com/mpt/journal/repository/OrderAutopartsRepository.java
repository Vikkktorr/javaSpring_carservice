package com.mpt.journal.repository;

import com.mpt.journal.model.OrderAutopartsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderAutopartsRepository extends JpaRepository<OrderAutopartsModel, Integer> {
    List<OrderAutopartsModel> findByOrderId(int orderId);
    List<OrderAutopartsModel> findByAutopartId(int autopartId);


    OrderAutopartsModel findByOrderIdAndAutopartId(int orderId, int autopartId);
}
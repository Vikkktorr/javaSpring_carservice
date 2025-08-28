package com.mpt.journal.repository;

import com.mpt.journal.model.OrderWorksModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderWorksRepository extends JpaRepository<OrderWorksModel, Integer> {
    List<OrderWorksModel> findByOrderId(int orderId);
    List<OrderWorksModel> findByWorkId(int workId);
}
package com.mpt.journal.repository;

import com.mpt.journal.model.OrdersModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrdersRepository extends JpaRepository<OrdersModel, Integer> {

    List<OrdersModel> findByDateOfAcceptance(LocalDate dateOfAcceptance);
    List<OrdersModel> findByDateOfCompletion(LocalDate dateOfCompletion);
    List<OrdersModel> findByCarId(int carId);
    List<OrdersModel> findByUserId(int userId);

}
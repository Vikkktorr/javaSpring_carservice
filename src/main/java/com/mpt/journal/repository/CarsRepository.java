package com.mpt.journal.repository;

import com.mpt.journal.model.CarsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarsRepository extends JpaRepository<CarsModel, Integer> {
    CarsModel findByStateNumber(String stateNumber);
}

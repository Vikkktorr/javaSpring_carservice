package com.mpt.journal.repository;

import com.mpt.journal.model.MechanicsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MechanicsRepository extends JpaRepository<MechanicsModel, Integer> {
    List<MechanicsModel> findBySurnameContainingIgnoreCase(String surname);
    List<MechanicsModel> findByNameContainingIgnoreCase(String name);
    List<MechanicsModel> findBySpecializationId(int specializationId);
}

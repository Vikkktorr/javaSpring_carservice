package com.mpt.journal.repository;

import com.mpt.journal.model.SpecializationsOfMechanicsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpecializationsOfMechanicsRepository extends JpaRepository<SpecializationsOfMechanicsModel, Integer> {
    List<SpecializationsOfMechanicsModel> findByTitleContainingIgnoreCase(String title);

    SpecializationsOfMechanicsModel findByTitle(String title);
}
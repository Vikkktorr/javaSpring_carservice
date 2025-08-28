package com.mpt.journal.repository;

import com.mpt.journal.model.AutopartsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutopartsRepository extends JpaRepository<AutopartsModel, Integer> {
    List<AutopartsModel> findByTitleContainingIgnoreCase(String title);
}
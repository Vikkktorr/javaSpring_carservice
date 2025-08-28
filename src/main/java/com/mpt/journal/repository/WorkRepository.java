
package com.mpt.journal.repository;

import com.mpt.journal.model.WorkModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkRepository extends JpaRepository<WorkModel, Integer> {
    List<WorkModel> findByTitleContainingIgnoreCase(String title);
}

package com.mpt.journal.service;

import com.mpt.journal.model.WorkModel;
import com.mpt.journal.repository.WorkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkServiceImpl implements WorkService {

    private final WorkRepository workRepository;

    @Autowired
    public WorkServiceImpl(WorkRepository workRepository) {
        this.workRepository = workRepository;
    }

    public List<WorkModel> findAllWorks() {
        return workRepository.findAll();
    }

    public WorkModel findWorkById(int id) {
        return workRepository.findById(id).orElse(null);
    }

    public WorkModel addWork(WorkModel work) {
        return workRepository.save(work);
    }

    public WorkModel updateWork(WorkModel work) {
        return workRepository.save(work);
    }

    public void deleteWork(int id) {
        workRepository.deleteById(id);
    }

    public List<WorkModel> findWorksByTitle(String title) {
        return workRepository.findByTitleContainingIgnoreCase(title);
    }
}

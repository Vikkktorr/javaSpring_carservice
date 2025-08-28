package com.mpt.journal.service;

import com.mpt.journal.model.WorkModel;

import java.util.List;

public interface WorkService {
    List<WorkModel> findAllWorks();
    WorkModel findWorkById(int id);
    WorkModel addWork(WorkModel work);
    WorkModel updateWork(WorkModel work);
    void deleteWork(int id);
    List<WorkModel> findWorksByTitle(String title);
}
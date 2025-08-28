package com.mpt.journal.service;

import com.mpt.journal.model.AutopartsModel;

import java.util.List;

public interface AutopartsService {
    List<AutopartsModel> findAllAutoparts();
    AutopartsModel findAutopartById(int id);
    AutopartsModel addAutopart(AutopartsModel autopart);
    AutopartsModel updateAutopart(AutopartsModel autopart);
    void deleteAutopart(int id);
    List<AutopartsModel> findAutopartsByTitle(String title);
}
package com.mpt.journal.service;

import com.mpt.journal.model.SpecializationsOfMechanicsModel;

import java.util.List;

public interface SpecializationsOfMechanicsService {
    List<SpecializationsOfMechanicsModel> findAllSpecializations();
    SpecializationsOfMechanicsModel findSpecializationById(int id);
    SpecializationsOfMechanicsModel addSpecialization(SpecializationsOfMechanicsModel specialization);
    SpecializationsOfMechanicsModel updateSpecialization(SpecializationsOfMechanicsModel specialization);
    void deleteSpecialization(int id);
    List<SpecializationsOfMechanicsModel> findSpecializationsByTitle(String title);
    SpecializationsOfMechanicsModel findSpecializationByTitle(String title);
}
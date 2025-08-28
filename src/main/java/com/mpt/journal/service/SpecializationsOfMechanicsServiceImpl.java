package com.mpt.journal.service;

import com.mpt.journal.model.SpecializationsOfMechanicsModel;
import com.mpt.journal.repository.SpecializationsOfMechanicsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecializationsOfMechanicsServiceImpl implements SpecializationsOfMechanicsService {

    private final SpecializationsOfMechanicsRepository specializationsOfMechanicsRepository;

    @Autowired
    public SpecializationsOfMechanicsServiceImpl(SpecializationsOfMechanicsRepository specializationsOfMechanicsRepository) {
        this.specializationsOfMechanicsRepository = specializationsOfMechanicsRepository;
    }

    public List<SpecializationsOfMechanicsModel> findAllSpecializations() {
        return specializationsOfMechanicsRepository.findAll();
    }

    public SpecializationsOfMechanicsModel findSpecializationById(int id) {
        return specializationsOfMechanicsRepository.findById(id).orElse(null);
    }

    public SpecializationsOfMechanicsModel addSpecialization(SpecializationsOfMechanicsModel specialization) {
        return specializationsOfMechanicsRepository.save(specialization);
    }

    public SpecializationsOfMechanicsModel updateSpecialization(SpecializationsOfMechanicsModel specialization) {
        return specializationsOfMechanicsRepository.save(specialization);
    }

    public void deleteSpecialization(int id) {
        specializationsOfMechanicsRepository.deleteById(id);
    }

    public List<SpecializationsOfMechanicsModel> findSpecializationsByTitle(String title) {
        return specializationsOfMechanicsRepository.findByTitleContainingIgnoreCase(title);
    }

    public SpecializationsOfMechanicsModel findSpecializationByTitle(String title) {
        return specializationsOfMechanicsRepository.findByTitle(title);
    }
}

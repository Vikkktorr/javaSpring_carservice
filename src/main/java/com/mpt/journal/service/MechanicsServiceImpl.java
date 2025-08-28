package com.mpt.journal.service;

import com.mpt.journal.model.MechanicsModel;
import com.mpt.journal.repository.MechanicsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MechanicsServiceImpl implements MechanicsService {

    private final MechanicsRepository mechanicsRepository;

    @Autowired
    public MechanicsServiceImpl(MechanicsRepository mechanicsRepository) {
        this.mechanicsRepository = mechanicsRepository;
    }

    public List<MechanicsModel> findAllMechanics() {
        return mechanicsRepository.findAll();
    }

    public MechanicsModel findMechanicById(int id) {
        return mechanicsRepository.findById(id).orElse(null);
    }

    public MechanicsModel addMechanic(MechanicsModel mechanic) {
        return mechanicsRepository.save(mechanic);
    }

    public MechanicsModel updateMechanic(MechanicsModel mechanic) {
        return mechanicsRepository.save(mechanic);
    }

    public void deleteMechanic(int id) {
        mechanicsRepository.deleteById(id);
    }

    public List<MechanicsModel> findMechanicsBySurname(String surname) {
        return mechanicsRepository.findBySurnameContainingIgnoreCase(surname);
    }

    public List<MechanicsModel> findMechanicsByName(String name) {
        return mechanicsRepository.findByNameContainingIgnoreCase(name);
    }

    public List<MechanicsModel> findMechanicsBySpecializationId(int specializationId) {
        return mechanicsRepository.findBySpecializationId(specializationId);
    }
}

package com.mpt.journal.service;

import com.mpt.journal.model.MechanicsModel;

import java.util.List;

public interface MechanicsService {
    List<MechanicsModel> findAllMechanics();
    MechanicsModel findMechanicById(int id);
    MechanicsModel addMechanic(MechanicsModel mechanic);
    MechanicsModel updateMechanic(MechanicsModel mechanic);
    void deleteMechanic(int id);
    List<MechanicsModel> findMechanicsBySurname(String surname);
    List<MechanicsModel> findMechanicsByName(String name);
    List<MechanicsModel> findMechanicsBySpecializationId(int specializationId);
}
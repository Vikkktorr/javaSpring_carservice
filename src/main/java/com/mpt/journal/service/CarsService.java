package com.mpt.journal.service;

import com.mpt.journal.model.CarsModel;

import java.util.List;

public interface CarsService {
    List<CarsModel> findAllCars();
    CarsModel findCarById(int id);
    CarsModel addCar(CarsModel car);
    CarsModel updateCar(CarsModel car);
    void deleteCar(int id);
    CarsModel findCarByStateNumber(String stateNumber);
}
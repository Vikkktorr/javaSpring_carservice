package com.mpt.journal.service;

import com.mpt.journal.model.CarsModel;
import com.mpt.journal.repository.CarsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarsServiceImpl implements CarsService {

    private final CarsRepository carsRepository;

    @Autowired
    public CarsServiceImpl(CarsRepository carsRepository) {
        this.carsRepository = carsRepository;
    }

    public List<CarsModel> findAllCars() {
        return carsRepository.findAll();
    }

    public CarsModel findCarById(int id) {
        return carsRepository.findById(id).orElse(null);
    }

    public CarsModel addCar(CarsModel car) {
        return carsRepository.save(car);
    }

    public CarsModel updateCar(CarsModel car) {
        return carsRepository.save(car);
    }

    public void deleteCar(int id) {
        carsRepository.deleteById(id);
    }


    public CarsModel findCarByStateNumber(String stateNumber) { return carsRepository.findByStateNumber(stateNumber); } // добавил метод
}

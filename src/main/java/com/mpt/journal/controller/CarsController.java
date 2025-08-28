
package com.mpt.journal.controller;

import com.mpt.journal.model.CarsModel;
import com.mpt.journal.service.CarsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cars")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class CarsController {

    @Autowired
    private CarsService carsService;

    @GetMapping
    public String getAllCars(Model model) {
        List<CarsModel> cars = carsService.findAllCars();
        model.addAttribute("cars", cars);
        return "carsList";
    }

    @PostMapping("/add")
    public String addCar(@RequestParam String stateNumber, @RequestParam String brand, @RequestParam String model, @RequestParam String yearOfRelease) {
        CarsModel car = new CarsModel(stateNumber, brand, model, yearOfRelease);
        carsService.addCar(car);
        return "redirect:/cars";
    }

    @PostMapping("/update")
    public String updateCar(@RequestParam int idCar,
                            @RequestParam String stateNumber,
                            @RequestParam String brand,
                            @RequestParam String model,
                            @RequestParam String yearOfRelease) {
        CarsModel existing = carsService.findCarById(idCar);
        if (existing != null) {
            existing.setStateNumber(stateNumber);
            existing.setBrand(brand);
            existing.setModel(model);
            existing.setYearOfRelease(yearOfRelease);
            carsService.updateCar(existing);
        }
        return "redirect:/cars";
    }

    @PostMapping("/delete")
    public String deleteCar(@RequestParam int idCar) {
        carsService.deleteCar(idCar);
        return "redirect:/cars";
    }


    @GetMapping("/searchByStateNumber")
    public String searchCarByStateNumber(@RequestParam String stateNumber, Model model) {
        CarsModel car = carsService.findCarByStateNumber(stateNumber);
        if (car != null) {
            model.addAttribute("cars", List.of(car));
        } else {
            model.addAttribute("cars", List.of());
        }
        return "carsList";
    }
}


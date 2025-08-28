package com.mpt.journal.controller;

import com.mpt.journal.model.MechanicsModel;
import com.mpt.journal.model.SpecializationsOfMechanicsModel;
import com.mpt.journal.service.MechanicsService;
import com.mpt.journal.service.SpecializationsOfMechanicsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/mechanics")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class MechanicsController {

    private final MechanicsService mechanicsService;
    private final SpecializationsOfMechanicsService specializationsService;

    @Autowired
    public MechanicsController(MechanicsService mechanicsService,
                               SpecializationsOfMechanicsService specializationsService) {
        this.mechanicsService = mechanicsService;
        this.specializationsService = specializationsService;
    }

    @GetMapping
    public String getAllMechanics(Model model) {
        List<MechanicsModel> mechanics = mechanicsService.findAllMechanics();
        List<SpecializationsOfMechanicsModel> specializations = specializationsService.findAllSpecializations();

        model.addAttribute("mechanics", mechanics);
        model.addAttribute("allSpecializations", specializations);
        return "mechanicsList";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("allSpecializations", specializationsService.findAllSpecializations());
        return "mechanicsList";
    }

    @PostMapping("/add")
    public String addMechanic(@RequestParam String surname, @RequestParam String name,
                              @RequestParam(required = false) String middleName,
                              @RequestParam int specializationId) {
        MechanicsModel mechanic = new MechanicsModel(surname, name, middleName, specializationId);
        mechanicsService.addMechanic(mechanic);
        return "redirect:/mechanics";
    }

    @PostMapping("/update")
    public String updateMechanic(@RequestParam int idMechanic,
                                 @RequestParam String surname,
                                 @RequestParam String name,
                                 @RequestParam(required = false) String middleName,
                                 @RequestParam int specializationId) {
        MechanicsModel existing = mechanicsService.findMechanicById(idMechanic);
        if (existing != null) {
            existing.setSurname(surname);
            existing.setName(name);
            existing.setMiddleName(middleName);
            existing.setSpecializationId(specializationId);
            mechanicsService.updateMechanic(existing);
        }
        return "redirect:/mechanics";
    }

    @PostMapping("/delete")
    public String deleteMechanic(@RequestParam int idMechanic) {
        mechanicsService.deleteMechanic(idMechanic);
        return "redirect:/mechanics";
    }

    @GetMapping("/searchById")
    public String searchMechanicById(@RequestParam int id, Model model) {
        MechanicsModel mechanic = mechanicsService.findMechanicById(id);
        if (mechanic != null) {
            model.addAttribute("mechanics", List.of(mechanic));
        } else {
            model.addAttribute("mechanics", List.of());
        }
        return "mechanicsList";
    }

    @GetMapping("/searchBySurname")
    public String searchMechanicsBySurname(@RequestParam String surname, Model model) {
        List<MechanicsModel> mechanics = mechanicsService.findMechanicsBySurname(surname);
        model.addAttribute("mechanics", mechanics);
        return "mechanicsList";
    }

    @GetMapping("/searchByName")
    public String searchMechanicsByName(@RequestParam String name, Model model) {
        List<MechanicsModel> mechanics = mechanicsService.findMechanicsByName(name);
        model.addAttribute("mechanics", mechanics);
        return "mechanicsList";
    }

    @GetMapping("/searchBySpecializationId")
    public String searchMechanicsBySpecializationId(@RequestParam int specializationId, Model model) {
        List<MechanicsModel> mechanics = mechanicsService.findMechanicsBySpecializationId(specializationId);
        model.addAttribute("mechanics", mechanics);
        return "mechanicsList";
    }
}

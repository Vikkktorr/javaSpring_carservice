// Controller:
package com.mpt.journal.controller;

import com.mpt.journal.model.SpecializationsOfMechanicsModel;
import com.mpt.journal.service.SpecializationsOfMechanicsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/specializations")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class SpecializationsOfMechanicsController {

    private final SpecializationsOfMechanicsService specializationsOfMechanicsService;

    @Autowired
    public SpecializationsOfMechanicsController(SpecializationsOfMechanicsService specializationsOfMechanicsService) {
        this.specializationsOfMechanicsService = specializationsOfMechanicsService;
    }

    @GetMapping
    public String getAllSpecializations(Model model) {
        List<SpecializationsOfMechanicsModel> specializations = specializationsOfMechanicsService.findAllSpecializations();
        model.addAttribute("specializations", specializations);
        return "specializationsList";
    }

    @PostMapping("/add")
    public String addSpecialization(@RequestParam String title) {
        SpecializationsOfMechanicsModel specialization = new SpecializationsOfMechanicsModel(title);
        specializationsOfMechanicsService.addSpecialization(specialization);
        return "redirect:/specializations";
    }

    @PostMapping("/update")
    public String updateSpecialization(@RequestParam int idSpecialization, @RequestParam String title) {
        SpecializationsOfMechanicsModel specialization = new SpecializationsOfMechanicsModel(idSpecialization, title);
        specializationsOfMechanicsService.updateSpecialization(specialization);
        return "redirect:/specializations";
    }

    @PostMapping("/delete")
    public String deleteSpecialization(@RequestParam int idSpecialization) {
        specializationsOfMechanicsService.deleteSpecialization(idSpecialization);
        return "redirect:/specializations";
    }

    @GetMapping("/searchById")
    public String searchSpecializationById(@RequestParam int idSpecialization, Model model) {
        SpecializationsOfMechanicsModel specialization = specializationsOfMechanicsService.findSpecializationById(idSpecialization);
        if (specialization != null) {
            model.addAttribute("specializations", List.of(specialization));
        } else {
            model.addAttribute("specializations", List.of());
        }
        return "specializationsList";
    }

    @GetMapping("/searchByTitle")
    public String searchSpecializationsByTitle(@RequestParam String title, Model model) {
        List<SpecializationsOfMechanicsModel> specializations = specializationsOfMechanicsService.findSpecializationsByTitle(title);
        model.addAttribute("specializations", specializations);
        return "specializationsList";
    }

    @GetMapping("/searchSpecializationByTitle")
    public String getSpecializationByTitle(@RequestParam String title, Model model){
        SpecializationsOfMechanicsModel specialization = specializationsOfMechanicsService.findSpecializationByTitle(title);
        if(specialization != null){
            model.addAttribute("specializations", List.of(specialization));
        } else {
            model.addAttribute("specializations", List.of());
        }
        return "specializationsList";
    }
}

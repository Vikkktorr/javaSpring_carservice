package com.mpt.journal.controller;

import com.mpt.journal.model.AutopartsModel;
import com.mpt.journal.service.AutopartsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/autoparts")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class AutopartsController {

    @Autowired
    private AutopartsService autopartsService;

    @GetMapping
    public String getAllAutoparts(Model model, Authentication authentication) {
        List<AutopartsModel> autoparts = autopartsService.findAllAutoparts();
        model.addAttribute("autoparts", autoparts);
        System.out.println("User roles: " + authentication.getAuthorities());
        return "autopartsList";
    }

    @PostMapping("/add")
    public String addAutopart(@RequestParam String title, @RequestParam double price) {
        AutopartsModel autopart = new AutopartsModel(0, title, price);
        autopartsService.addAutopart(autopart);
        return "redirect:/autoparts";
    }

    @PostMapping("/update")
    public String updateAutopart(@RequestParam int idAutopart,
                                 @RequestParam String title,
                                 @RequestParam double price) {
        AutopartsModel existing = autopartsService.findAutopartById(idAutopart);
        if (existing != null) {
            existing.setTitle(title);
            existing.setPrice(price);
            autopartsService.updateAutopart(existing);
        }
        return "redirect:/autoparts";
    }

    @PostMapping("/delete")
    public String deleteAutopart(@RequestParam int idAutopart) {
        autopartsService.deleteAutopart(idAutopart);
        return "redirect:/autoparts";
    }

    @GetMapping("/searchById")
    public String searchAutopartById(@RequestParam int idAutopart, Model model) {
        AutopartsModel autopart = autopartsService.findAutopartById(idAutopart);
        if (autopart != null) {
            model.addAttribute("autoparts", List.of(autopart));
        } else {
            model.addAttribute("autoparts", List.of());
        }
        return "autopartsList";
    }

    @GetMapping("/searchByTitle")
    public String searchAutopartByTitle(@RequestParam String title, Model model) {
        List<AutopartsModel> autoparts = autopartsService.findAutopartsByTitle(title);
        model.addAttribute("autoparts", autoparts);
        return "autopartsList";
    }
}
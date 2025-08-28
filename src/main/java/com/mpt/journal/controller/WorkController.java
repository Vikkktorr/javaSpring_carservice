
package com.mpt.journal.controller;

import com.mpt.journal.model.WorkModel;
import com.mpt.journal.service.WorkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/works")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class WorkController {

    private final WorkService workService;

    @Autowired
    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    @GetMapping
    public String getAllWorks(Model model) {
        List<WorkModel> works = workService.findAllWorks();
        model.addAttribute("works", works);
        return "worksList";
    }

    @PostMapping("/add")
    public String addWork(@RequestParam String title, @RequestParam double price) {
        WorkModel work = new WorkModel(title, price);
        workService.addWork(work);
        return "redirect:/works";
    }

    @PostMapping("/update")
    public String updateWork(@RequestParam int idWork,
                             @RequestParam String title,
                             @RequestParam double price) {
        WorkModel existing = workService.findWorkById(idWork);
        if (existing != null) {
            existing.setTitle(title);
            existing.setPrice(price);
            workService.updateWork(existing);
        }
        return "redirect:/works";
    }

    @PostMapping("/delete")
    public String deleteWork(@RequestParam int idWork) {
        workService.deleteWork(idWork);
        return "redirect:/works";
    }

    @GetMapping("/searchById")
    public String searchWorkById(@RequestParam int idWork, Model model) {
        WorkModel work = workService.findWorkById(idWork);
        if (work != null) {
            model.addAttribute("works", List.of(work));
        } else {
            model.addAttribute("works", List.of());
        }
        return "worksList";
    }

    @GetMapping("/searchByTitle")
    public String searchWorksByTitle(@RequestParam String title, Model model) {
        List<WorkModel> works = workService.findWorksByTitle(title);
        model.addAttribute("works", works);
        return "worksList";
    }
}

package com.mpt.journal.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/adminPanel")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class AdminController {

    @GetMapping
    public String adminPanel(Model model) {
        return "adminPanel";
    }
}
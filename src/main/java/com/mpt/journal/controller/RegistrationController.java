package com.mpt.journal.controller;

import com.mpt.journal.model.roleEnum;
import com.mpt.journal.model.UsersModel;
import com.mpt.journal.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;


@Controller
public class RegistrationController {

    @Autowired
    private UsersService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/registration")
    public String registration(Model model) {
        model.addAttribute("user", new UsersModel());
        model.addAttribute("allRoles", roleEnum.values());
        return "registration";
    }

    @PostMapping("/registration")
    public String addUser(@ModelAttribute("user") UsersModel user,
                          @RequestParam("role") String role,
                          Model model) {


        UsersModel userFromDb = userService.findUserByEmail(user.getEmail());
        if (userFromDb != null) {
            model.addAttribute("message", "Пользователь с таким email уже существует");
            model.addAttribute("allRoles", roleEnum.values());
            return "registration";
        }

        roleEnum selectedRole = roleEnum.valueOf(role);
        user.setRoleId(selectedRole.ordinal() + 1);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setActive(true);

        userService.addUser(user);
        return "redirect:/login";
    }
}
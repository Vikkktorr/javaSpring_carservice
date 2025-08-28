//package com.mpt.journal.controller;
//
//import com.mpt.journal.model.RolesModel;
//import com.mpt.journal.service.RolesService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@Controller
//@RequestMapping("/roles")
//public class RolesController {
//
//    @Autowired
//    private RolesService rolesService;
//
//    @GetMapping
//    public String getAllRoles(Model model) {
//        List<RolesModel> roles = rolesService.findAllRoles();
//        model.addAttribute("roles", roles);
//        return "rolesList";
//    }
//
//    @PostMapping("/add")
//    public String addRole(@RequestParam String title) {
//        RolesModel role = new RolesModel(title);
//        rolesService.addRole(role);
//        return "redirect:/roles";
//    }
//
//    @PostMapping("/update")
//    public String updateRole(@RequestParam int idRole, @RequestParam String title) {
//        RolesModel role = new RolesModel(idRole, title);
//        rolesService.updateRole(role);
//        return "redirect:/roles";
//    }
//
//    @PostMapping("/delete")
//    public String deleteRole(@RequestParam int idRole) {
//        rolesService.deleteRole(idRole);
//        return "redirect:/roles";
//    }
//
//    @GetMapping("/searchById")
//    public String searchRoleById(@RequestParam int idRole, Model model) {
//        RolesModel role = rolesService.findRoleById(idRole);
//        if (role != null) {
//            model.addAttribute("roles", List.of(role));
//        } else {
//            model.addAttribute("roles", List.of());
//        }
//        return "rolesList";
//    }
//
//    @GetMapping("/searchByTitle")
//    public String searchRoleByTitle(@RequestParam String title, Model model) {
//        List<RolesModel> roles = rolesService.findRolesByTitle(title);
//        model.addAttribute("roles", roles);
//        return "rolesList";
//    }
//
//    @GetMapping("/searchRoleByTitle")
//    public String getRoleByTitle(@RequestParam String title, Model model){
//        RolesModel role = rolesService.findRoleByTitle(title);
//        if(role != null){
//            model.addAttribute("roles", List.of(role));
//        } else {
//            model.addAttribute("roles", List.of());
//        }
//        return "rolesList";
//    }
//}

// Controller:

package com.mpt.journal.controller;

import com.mpt.journal.model.UsersModel;
import com.mpt.journal.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/users")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class UsersController {

    private final UsersService usersService;

    @Autowired
    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping
    public String getAllUsers(Model model) {
        List<UsersModel> users = usersService.findAllUsers();
        model.addAttribute("users", users);
        return "usersList";
    }

    @PostMapping("/add")
    public String addUser(@RequestParam String email, @RequestParam String password, @RequestParam String surname, @RequestParam String name, @RequestParam(required = false) String middleName, @RequestParam(required = false) String phoneNumber, @RequestParam int roleId) {
        UsersModel user = new UsersModel(email, password, surname, name, middleName, phoneNumber, roleId);
        usersService.addUser(user);
        return "redirect:/users";
    }

    @PostMapping("/update")
    public String updateUser(@RequestParam int idUser,
                             @RequestParam String email,
                             @RequestParam String password,
                             @RequestParam String surname,
                             @RequestParam String name,
                             @RequestParam(required = false) String middleName,
                             @RequestParam(required = false) String phoneNumber,
                             @RequestParam int roleId) {
        // Находим существующего пользователя
        UsersModel existing = usersService.findUserById(idUser);
        if (existing != null) {
            // Обновляем поля
            existing.setEmail(email);
            existing.setPassword(password);
            existing.setSurname(surname);
            existing.setName(name);
            existing.setMiddleName(middleName);
            existing.setPhoneNumber(phoneNumber);
            existing.setRoleId(roleId);
            // Сохраняем обновленного пользователя
            usersService.updateUser(existing);
        }
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam int idUser) {
        usersService.deleteUser(idUser);
        return "redirect:/users";
    }

    @GetMapping("/searchById")
    public String searchUserById(@RequestParam int idUser, Model model) {
        UsersModel user = usersService.findUserById(idUser);
        if (user != null) {
            model.addAttribute("users", List.of(user));
        } else {
            model.addAttribute("users", List.of());
        }
        return "usersList";
    }

    @GetMapping("/searchByEmail")
    public String searchUserByEmail(@RequestParam String email, Model model) {
        UsersModel user = usersService.findUserByEmail(email);
        if (user != null) {
            model.addAttribute("users", List.of(user));
        } else {
            model.addAttribute("users", List.of());
        }
        return "usersList";
    }

    @GetMapping("/searchBySurname")
    public String searchUsersBySurname(@RequestParam String surname, Model model) {
        List<UsersModel> users = usersService.findUsersBySurname(surname);
        model.addAttribute("users", users);
        return "usersList";
    }

    @GetMapping("/searchByName")
    public String searchUsersByName(@RequestParam String name, Model model) {
        List<UsersModel> users = usersService.findUsersByName(name);
        model.addAttribute("users", users);
        return "usersList";
    }

    @GetMapping("/searchByRoleId")
    public String searchUsersByRoleId(@RequestParam int roleId, Model model) {
        List<UsersModel> users = usersService.findUsersByRoleId(roleId);
        model.addAttribute("users", users);
        return "usersList";
    }
}

package com.mpt.journal.controller;

import com.mpt.journal.model.*;
import com.mpt.journal.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/orders")
@PreAuthorize("hasAnyAuthority('ADMIN', 'MECHANIC')")
public class OrdersController {

    private final OrdersService ordersService;
    private final CarsService carsService;
    private final UsersService usersService;

    @Autowired
    public OrdersController(OrdersService ordersService, CarsService carsService,
                            UsersService usersService) {
        this.ordersService = ordersService;
        this.carsService = carsService;
        this.usersService = usersService;
    }

    @GetMapping
    public String getAllOrders(Model model) {
        List<OrdersModel> orders = ordersService.findAllOrders();
        List<CarsModel> cars = carsService.findAllCars();
        List<UsersModel> users = usersService.findAllUsers();

        model.addAttribute("orders", orders);
        model.addAttribute("allCars", cars);
        model.addAttribute("allUsers", users);
        return "ordersList";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("allCars", carsService.findAllCars());
        model.addAttribute("allUsers", usersService.findAllUsers());
        return "ordersList";
    }

    @PostMapping("/add")
    public String addOrder(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfAcceptance,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfCompletion,
            @RequestParam BigDecimal totalCost,
            @RequestParam int carId,
            @RequestParam int userId) {

        OrdersModel order = new OrdersModel(dateOfAcceptance, dateOfCompletion, totalCost, carId, userId);
        ordersService.addOrder(order);
        return "redirect:/orders";
    }

    @PostMapping("/update")
    public String updateOrder(
            @RequestParam int id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfAcceptance,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfCompletion,
            @RequestParam BigDecimal totalCost,
            @RequestParam int carId,
            @RequestParam int userId) {

        OrdersModel existing = ordersService.findOrderById(id);
        if (existing != null) {
            existing.setDateOfAcceptance(dateOfAcceptance);
            existing.setDateOfCompletion(dateOfCompletion);
            existing.setTotalCost(totalCost);
            existing.setCarId(carId);
            existing.setUserId(userId);
            ordersService.updateOrder(existing);
        }
        return "redirect:/orders";
    }

    @GetMapping("/searchById")
    public String searchOrderById(@RequestParam int id, Model model) {
        OrdersModel order = ordersService.findOrderById(id);
        if (order != null) {
            model.addAttribute("orders", List.of(order));
        } else {
            model.addAttribute("orders", List.of());
        }
        return "ordersList";
    }

    @GetMapping("/searchByDateOfAcceptance")
    public String searchOrdersByDateOfAcceptance(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfAcceptance,
            Model model) {
        List<OrdersModel> orders = ordersService.findOrdersByDateOfAcceptance(dateOfAcceptance);
        model.addAttribute("orders", orders);
        return "ordersList";
    }

    @GetMapping("/searchByDateOfCompletion")
    public String searchOrdersByDateOfCompletion(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfCompletion,
            Model model) {
        List<OrdersModel> orders = ordersService.findOrdersByDateOfCompletion(dateOfCompletion);
        model.addAttribute("orders", orders);
        return "ordersList";
    }

    @GetMapping("/searchByCarId")
    public String searchOrdersByCarId(@RequestParam int carId, Model model) {
        List<OrdersModel> orders = ordersService.findOrdersByCarId(carId);
        model.addAttribute("orders", orders);
        return "ordersList";
    }

    @GetMapping("/searchByUserId")
    public String searchOrdersByUserId(@RequestParam int userId, Model model) {
        List<OrdersModel> orders = ordersService.findOrdersByUserId(userId);
        model.addAttribute("orders", orders);
        return "ordersList";
    }
}

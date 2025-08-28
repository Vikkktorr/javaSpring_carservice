package com.mpt.journal.controller;

import com.mpt.journal.model.*;
import com.mpt.journal.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/ordermechanics")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class OrderMechanicsController {

    private final OrderMechanicsService orderMechanicsService;
    private final OrdersService ordersService;
    private final MechanicsService mechanicsService;

    @Autowired
    public OrderMechanicsController(OrderMechanicsService orderMechanicsService,
                                    OrdersService ordersService,
                                    MechanicsService mechanicsService) {
        this.orderMechanicsService = orderMechanicsService;
        this.ordersService = ordersService;
        this.mechanicsService = mechanicsService;
    }

    @GetMapping
    public String getAllOrderMechanics(@RequestParam(required = false) Integer editId, Model model) {
        List<OrderMechanicsModel> orderMechanics = orderMechanicsService.findAll();
        List<OrdersModel> orders = ordersService.findAllOrders();
        List<MechanicsModel> mechanics = mechanicsService.findAllMechanics();

        model.addAttribute("orderMechanics", orderMechanics);
        model.addAttribute("allOrders", orders);
        model.addAttribute("allMechanics", mechanics);
        model.addAttribute("editingId", editId);
        return "orderMechanicsList";
    }

    @PostMapping("/add")
    public String addOrderMechanic(@RequestParam int orderId,
                                   @RequestParam int mechanicId) {
        OrderMechanicsModel orderMechanic = new OrderMechanicsModel(orderId, mechanicId);
        orderMechanicsService.save(orderMechanic);
        return "redirect:/ordermechanics";
    }

    @PostMapping("/update")
    public String updateOrderMechanic(@RequestParam int idOrderMechanics,
                                      @RequestParam int orderId,
                                      @RequestParam int mechanicId) {
        OrderMechanicsModel existing = orderMechanicsService.findById(idOrderMechanics);
        if (existing != null) {
            existing.setOrderId(orderId);
            existing.setMechanicId(mechanicId);
            orderMechanicsService.save(existing);
        }
        return "redirect:/ordermechanics";
    }

    @PostMapping("/delete")
    public String deleteOrderMechanic(@RequestParam int idOrderMechanics) {
        orderMechanicsService.deleteById(idOrderMechanics);
        return "redirect:/ordermechanics";
    }

    @GetMapping("/searchByOrderId")
    public String searchByOrderId(@RequestParam int orderId, Model model) {
        List<OrderMechanicsModel> orderMechanics = orderMechanicsService.findByOrderId(orderId);
        model.addAttribute("orderMechanics", orderMechanics);
        return "orderMechanicsList";
    }

    @GetMapping("/searchByMechanicId")
    public String searchByMechanicId(@RequestParam int mechanicId, Model model) {
        List<OrderMechanicsModel> orderMechanics = orderMechanicsService.findByMechanicId(mechanicId);
        model.addAttribute("orderMechanics", orderMechanics);
        return "orderMechanicsList";
    }
}
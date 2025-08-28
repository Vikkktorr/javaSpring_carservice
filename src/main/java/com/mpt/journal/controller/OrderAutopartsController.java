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
@RequestMapping("/orderautoparts")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class OrderAutopartsController {

    private final OrderAutopartsService orderAutopartsService;
    private final OrdersService ordersService;
    private final AutopartsService autopartsService;

    @Autowired
    public OrderAutopartsController(OrderAutopartsService orderAutopartsService,
                                    OrdersService ordersService,
                                    AutopartsService autopartsService) {
        this.orderAutopartsService = orderAutopartsService;
        this.ordersService = ordersService;
        this.autopartsService = autopartsService;
    }

    @GetMapping
    public String getAllOrderAutoparts(Model model) {
        List<OrderAutopartsModel> orderAutoparts = orderAutopartsService.findAll();
        List<OrdersModel> orders = ordersService.findAllOrders();
        List<AutopartsModel> autoparts = autopartsService.findAllAutoparts();

        model.addAttribute("orderAutoparts", orderAutoparts);
        model.addAttribute("allOrders", orders);
        model.addAttribute("allAutoparts", autoparts);
        return "orderAutopartsList";
    }

    @PostMapping("/add")
    public String addOrderAutopart(@RequestParam int orderId,
                                   @RequestParam int autopartId) {
        OrderAutopartsModel orderAutopart = new OrderAutopartsModel(orderId, autopartId);
        orderAutopartsService.save(orderAutopart);
        return "redirect:/orderautoparts";
    }

    @PostMapping("/update")
    public String updateOrderAutopart(@RequestParam int idPartsInOrder,
                                      @RequestParam int orderId,
                                      @RequestParam int autopartId) {
        OrderAutopartsModel existing = orderAutopartsService.findById(idPartsInOrder);
        if (existing != null) {
            existing.setOrderId(orderId);
            existing.setAutopartId(autopartId);
            orderAutopartsService.save(existing);
        }
        return "redirect:/orderautoparts";
    }

    @PostMapping("/delete")
    public String deleteOrderAutopart(@RequestParam int idPartsInOrder) {
        orderAutopartsService.deleteById(idPartsInOrder);
        return "redirect:/orderautoparts";
    }

    @GetMapping("/searchByOrderId")
    public String searchByOrderId(@RequestParam int orderId, Model model) {
        List<OrderAutopartsModel> orderAutoparts = orderAutopartsService.findByOrderId(orderId);
        model.addAttribute("orderAutoparts", orderAutoparts);
        return "orderAutopartsList";
    }

    @GetMapping("/searchByAutopartId")
    public String searchByAutopartId(@RequestParam int autopartId, Model model) {
        List<OrderAutopartsModel> orderAutoparts = orderAutopartsService.findByAutopartId(autopartId);
        model.addAttribute("orderAutoparts", orderAutoparts);
        return "orderAutopartsList";
    }
}
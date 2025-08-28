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
@RequestMapping("/orderworks")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class OrderWorksController {

    private final OrderWorksService orderWorksService;
    private final OrdersService ordersService;
    private final WorkService workService;

    @Autowired
    public OrderWorksController(OrderWorksService orderWorksService,
                                OrdersService ordersService,
                                WorkService workService) {
        this.orderWorksService = orderWorksService;
        this.ordersService = ordersService;
        this.workService = workService;
    }

    @GetMapping
    public String getAllOrderWorks(@RequestParam(required = false) Integer editId, Model model) {
        List<OrderWorksModel> orderWorks = orderWorksService.findAll();
        List<OrdersModel> orders = ordersService.findAllOrders();
        List<WorkModel> works = workService.findAllWorks();

        model.addAttribute("orderWorks", orderWorks);
        model.addAttribute("allOrders", orders);
        model.addAttribute("allWorks", works);
        model.addAttribute("editingId", editId);
        return "orderWorksList";
    }

    @PostMapping("/add")
    public String addOrderWork(@RequestParam int orderId,
                               @RequestParam int workId) {
        OrderWorksModel orderWork = new OrderWorksModel(orderId, workId);
        orderWorksService.save(orderWork);
        return "redirect:/orderworks";
    }

    @PostMapping("/update")
    public String updateOrderWork(@RequestParam int idWorksInOrder,
                                  @RequestParam int orderId,
                                  @RequestParam int workId) {
        OrderWorksModel existing = orderWorksService.findById(idWorksInOrder);
        if (existing != null) {
            existing.setOrderId(orderId);
            existing.setWorkId(workId);
            orderWorksService.save(existing);
        }
        return "redirect:/orderworks";
    }

    @PostMapping("/delete")
    public String deleteOrderWork(@RequestParam int idWorksInOrder) {
        orderWorksService.deleteById(idWorksInOrder);
        return "redirect:/orderworks";
    }

    @GetMapping("/searchByOrderId")
    public String searchByOrderId(@RequestParam int orderId, Model model) {
        List<OrderWorksModel> orderWorks = orderWorksService.findByOrderId(orderId);
        model.addAttribute("orderWorks", orderWorks);
        return "orderWorksList";
    }

    @GetMapping("/searchByWorkId")
    public String searchByWorkId(@RequestParam int workId, Model model) {
        List<OrderWorksModel> orderWorks = orderWorksService.findByWorkId(workId);
        model.addAttribute("orderWorks", orderWorks);
        return "orderWorksList";
    }
}
package com.tjdz.chapter04.controller;

import com.tjdz.chapter04.entity.House;
import com.tjdz.chapter04.entity.Order;
import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.service.HouseService;
import com.tjdz.chapter04.service.OrderService;
import com.tjdz.chapter04.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private HouseService houseService;
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("orders", orderService.listAll());
        return "order/list";
    }

    @GetMapping("/toAdd")
    public String toAdd(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        List<House> houses = houseService.listAll();
        List<User> tenants = userService.listByRole("tenant");
        List<User> landlords = userService.listByRole("landlord");
        model.addAttribute("houses", houses);
        model.addAttribute("tenants", tenants);
        model.addAttribute("landlords", landlords);
        return "order/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Order order, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        orderService.add(order);
        return "redirect:/order/list";
    }

    @GetMapping("/toEdit/{id}")
    public String toEdit(@PathVariable Integer id, Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("order", orderService.getById(id));
        model.addAttribute("houses", houseService.listAll());
        model.addAttribute("tenants", userService.listByRole("tenant"));
        model.addAttribute("landlords", userService.listByRole("landlord"));
        return "order/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Order order, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        orderService.update(order);
        return "redirect:/order/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        orderService.delete(id);
        return "redirect:/order/list";
    }

    @PostMapping("/search")
    public String search(@RequestParam String keyword, Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("orders", orderService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "order/list";
    }
}

package com.tjdz.chapter04.controller;

import com.tjdz.chapter04.entity.House;
import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.service.HouseService;
import com.tjdz.chapter04.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/house")
public class HouseController {

    @Autowired
    private HouseService houseService;
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("houses", houseService.listAll());
        return "house/list";
    }

    @GetMapping("/toAdd")
    public String toAdd(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        List<User> landlords = userService.listByRole("landlord");
        model.addAttribute("landlords", landlords);
        return "house/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute House house, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        houseService.add(house);
        return "redirect:/house/list";
    }

    @GetMapping("/toEdit/{id}")
    public String toEdit(@PathVariable Integer id, Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("house", houseService.getById(id));
        model.addAttribute("landlords", userService.listByRole("landlord"));
        return "house/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute House house, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        houseService.update(house);
        return "redirect:/house/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        houseService.delete(id);
        return "redirect:/house/list";
    }

    @PostMapping("/search")
    public String search(@RequestParam String keyword, Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("houses", houseService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "house/list";
    }
}

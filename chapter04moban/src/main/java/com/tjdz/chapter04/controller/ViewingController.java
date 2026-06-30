package com.tjdz.chapter04.controller;

import com.tjdz.chapter04.entity.House;
import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.entity.Viewing;
import com.tjdz.chapter04.service.HouseService;
import com.tjdz.chapter04.service.UserService;
import com.tjdz.chapter04.service.ViewingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/viewing")
public class ViewingController {

    @Autowired
    private ViewingService viewingService;
    @Autowired
    private HouseService houseService;
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("viewings", viewingService.listAll());
        return "viewing/list";
    }

    @GetMapping("/toAdd")
    public String toAdd(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("houses", houseService.listAll());
        model.addAttribute("tenants", userService.listByRole("tenant"));
        return "viewing/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Viewing viewing, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        viewingService.add(viewing);
        return "redirect:/viewing/list";
    }

    @GetMapping("/confirm/{id}")
    public String confirm(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        viewingService.updateStatus(id, "已确认");
        return "redirect:/viewing/list";
    }

    @GetMapping("/complete/{id}")
    public String complete(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        viewingService.updateStatus(id, "已看房");
        return "redirect:/viewing/list";
    }

    @GetMapping("/cancel/{id}")
    public String cancel(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        viewingService.updateStatus(id, "已取消");
        return "redirect:/viewing/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        viewingService.delete(id);
        return "redirect:/viewing/list";
    }
}

package com.tjdz.chapter04.controller;

import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/tenant")
public class TenantController {

    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("tenants", userService.listByRole("tenant"));
        return "tenant/list";
    }

    @PostMapping("/search")
    public String search(@RequestParam String keyword, Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) return "redirect:/login";
        model.addAttribute("tenants", userService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "tenant/list";
    }
}

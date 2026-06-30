package com.tjdz.chapter04.controller;

import com.tjdz.chapter04.entity.User;
import com.tjdz.chapter04.service.HouseService;
import com.tjdz.chapter04.service.OrderService;
import com.tjdz.chapter04.service.UserService;
import com.tjdz.chapter04.service.ViewingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

@Controller
public class IndexController {

    @Autowired
    private HouseService houseService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private UserService userService;
    @Autowired
    private ViewingService viewingService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session, Model model) {
        User user = userService.login(username, password);
        if (user != null && user.getStatus() == 1) {
            session.setAttribute("loginUser", user);
            return "redirect:/";
        }
        model.addAttribute("error", "用户名或密码错误");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/")
    public String dashboard(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) {
            return "redirect:/login";
        }
        // Dashboard stats
        long totalHouses = houseService.countTotal();
        long rentedHouses = houseService.countByStatus("已租");
        long availableHouses = houseService.countByStatus("待租");
        long activeOrders = orderService.countByStatus("进行中");
        long pendingViewings = viewingService.countByStatus("待确认");
        long totalTenants = userService.listByRole("tenant").size();

        model.addAttribute("totalHouses", totalHouses);
        model.addAttribute("rentedHouses", rentedHouses);
        model.addAttribute("availableHouses", availableHouses);
        model.addAttribute("rentalRate", totalHouses > 0 ? rentedHouses * 100 / totalHouses : 0);
        model.addAttribute("activeOrders", activeOrders);
        model.addAttribute("pendingRent", orderService.sumActiveRent());
        model.addAttribute("pendingViewings", pendingViewings);
        model.addAttribute("totalTenants", totalTenants);
        model.addAttribute("totalLandlords", userService.listByRole("landlord").size());

        return "dashboard";
    }
}

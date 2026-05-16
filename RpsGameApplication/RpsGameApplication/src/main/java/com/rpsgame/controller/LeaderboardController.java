package com.rpsgame.controller;

import com.rpsgame.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LeaderboardController {

    @Autowired
    private UserService userService;

    @GetMapping("/leaderboard")
    public String leaderboard(Model model) {

        model.addAttribute("users", userService.getLeaderboard());

        return "leaderboard";
    }
}

package com.rpsgame.controller;

import com.rpsgame.entity.User;
import com.rpsgame.service.GameService;
import com.rpsgame.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GameController {

    @Autowired
    private GameService gameService;

    @Autowired
    private UserService userService;

    @GetMapping("/game")
    public String gamePage() {
        return "game";
    }
    @PostMapping("/play")
    public String play(
            @RequestParam String choice,
            HttpSession session,
            Model model
    ) {

        User user = (User) session.getAttribute("user");

        String[] result = gameService.playGame(choice, user);

        userService.save(user);

        model.addAttribute("userChoice", choice);
        model.addAttribute("computerChoice", result[0]);
        model.addAttribute("result", result[1]);

        return "game";
    }
}

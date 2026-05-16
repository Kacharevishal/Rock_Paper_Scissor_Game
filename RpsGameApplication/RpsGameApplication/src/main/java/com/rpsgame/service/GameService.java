package com.rpsgame.service;

import com.rpsgame.entity.GameHistory;
import com.rpsgame.entity.User;
import com.rpsgame.repository.GameHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GameService {

    @Autowired
    private GameHistoryRepository gameHistoryRepository;

    public String[] playGame(String userChoice, User user) {

        String[] choices = {"Rock", "Paper", "Scissors"};

        Random random = new Random();

        String computerChoice = choices[random.nextInt(3)];

        String result;

        if(userChoice.equals(computerChoice)) {
            result = "Draw";
        }
        else if(
                (userChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
                        (userChoice.equals("Paper") && computerChoice.equals("Rock")) ||
                        (userChoice.equals("Scissors") && computerChoice.equals("Paper"))
        ) {
            result = "Win";
            user.setScore(user.getScore() + 10);
        }
        else {
            result = "Lose";
        }

        GameHistory history = new GameHistory();

        history.setUsername(user.getUsername());
        history.setUserChoice(userChoice);
        history.setComputerChoice(computerChoice);
        history.setResult(result);

        gameHistoryRepository.save(history);

        return new String[]{computerChoice, result};
    }
}

package com.rpsgame.service;

import com.rpsgame.entity.User;
import com.rpsgame.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        return userRepository.save(user);
    }

    public User login(String email, String password) {

        Optional<User> user = userRepository.findByEmail(email);
        if(user.isPresent() && user.get().getPassword().equals(password)) {
            return user.get();
        }

        return null;
    }

    public List<User> getLeaderboard() {
        return userRepository.findAll()
                .stream()
                .sorted((a,b) -> b.getScore() - a.getScore())
                .toList();
    }

    public User save(User user) {
        return userRepository.save(user);
    }
}

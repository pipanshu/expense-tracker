package com.pipanshu.expensetracker.service;

import com.pipanshu.expensetracker.model.User;
import com.pipanshu.expensetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User registerUser(User user){
        return userRepository.save(user);
    }
}

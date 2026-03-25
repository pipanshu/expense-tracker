package com.pipanshu.expense_tracker.service;

import com.pipanshu.expense_tracker.model.User;
import com.pipanshu.expense_tracker.repository.UserRepository;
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

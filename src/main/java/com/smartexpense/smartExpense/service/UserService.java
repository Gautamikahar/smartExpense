package com.smartexpense.smartExpense.service;




import com.smartexpense.smartExpense.model.User;

import java.util.Optional;

public interface UserService {
    User register(User user);
    Optional<User> findByEmail(String email);
    Optional<User> findById(Long id);
}


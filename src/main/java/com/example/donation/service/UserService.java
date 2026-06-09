package com.example.donation.service;

import com.example.donation.entity.User;
import java.util.List;

public interface UserService {
    Long createUser(User user);
    boolean deleteUser(Long id);
    boolean updateUser(User user);
    User getUserById(Long id);
    List<User> getAllUsers();
}

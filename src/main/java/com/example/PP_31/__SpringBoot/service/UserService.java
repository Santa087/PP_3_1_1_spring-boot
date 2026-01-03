package com.example.PP_31.__SpringBoot.service;


import com.example.PP_31.__SpringBoot.models.User;

import java.util.List;

public interface UserService {
    List<User> getAll();
    User getById(Long id);
    void create(User user);
    void update(User user);
    void delete(Long id);
}

package com.example.PP_31.__SpringBoot.dao;


import com.example.PP_31.__SpringBoot.models.User;

import java.util.List;

public interface UserDao {
    List<User> findAll();
    User findById(Long id);
    void save(User user);
    void update(User user);
    void deleteById(Long id);

}

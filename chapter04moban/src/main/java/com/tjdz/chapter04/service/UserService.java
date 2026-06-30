package com.tjdz.chapter04.service;

import com.tjdz.chapter04.entity.User;

import java.util.List;

public interface UserService {
    List<User> listByRole(String role);
    User getById(Integer id);
    User login(String username, String password);
    List<User> search(String keyword);
}

package ru.naumen.moviesapp.service;

import ru.naumen.moviesapp.entity.User;

public interface UserService {
    User getUser(String username);

    void addUser(User user);
}

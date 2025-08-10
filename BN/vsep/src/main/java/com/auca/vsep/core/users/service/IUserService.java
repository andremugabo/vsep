package com.auca.vsep.core.users.service;

import com.auca.vsep.core.users.model.User;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface IUserService {
    User registerUser(User user);

    User updateUser(User user);

    User getUserById(UUID id);

    void delete(UUID id);

    List<User> getAllUsers();

    List<User> getActiveUser(Boolean active);

    Optional<User> login(String email, String password);

    long countAllUsers();

    long countUmugandaEvents();

    long countHealthReports();

    long countActiveAlerts();
}

package com.auca.vsep.controller.user;

import com.auca.vsep.core.systemAlert.service.ISystemAlertService;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.users.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/user")
@Tag(name = "User Management", description = "Endpoints for creating, updating, and retrieving users")
public class UserController {

    private final IUserService userService;
    private final ISystemAlertService systemAlertService;

    @Operation(summary = "Create a new user", description = "Registers a new user and triggers a welcome alert")
    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User theUser) {
        User savedUser = userService.registerUser(theUser);
        if (Objects.nonNull(savedUser)) {
            User getUser = userService.getUserById(savedUser.getId());
            systemAlertService.createWelcomeAlert(theUser);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @Operation(summary = "Get all users", description = "Returns a list of all registered users")
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> getAll = userService.getAllUsers();
        return ResponseEntity.ok(getAll);
    }

    @Operation(summary = "Update user details", description = "Updates a user's basic info by ID")
    @PutMapping("/update/{id}")
    public ResponseEntity<User> updateUser(@PathVariable UUID id, @RequestBody User theUser) {
        User existingUser = userService.getUserById(id);
        if (existingUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existingUser.setFirstName(theUser.getFirstName());
        existingUser.setLastName(theUser.getLastName());
        existingUser.setEmail(theUser.getEmail());
        existingUser.setRole(theUser.getRole());
        existingUser.setGender(theUser.getGender());

        User updatedUser = userService.updateUser(existingUser);
        return ResponseEntity.ok(updatedUser);
    }



    @Operation(summary = "Login a user", description = "Authenticates user by email and password")
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User theUser) {
        Optional<User> user = userService.login(theUser.getEmail(), theUser.getPassword());

        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }



    @Operation(summary = "Get user by ID", description = "Fetches a single user by their unique ID")
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable UUID id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(user);
    }

    @PutMapping("/active/{id}")
    @Operation(summary = "Toggle user active status", description = "Activate or deactivate a user by setting 'active' to true or false")
    public ResponseEntity<?> updateUserActiveStatus(@PathVariable UUID id, @RequestBody User theUser) {
        User existingUser = userService.getUserById(id);
        if (existingUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        existingUser.setActive(theUser.isActive());
        User updatedUser = userService.updateUser(existingUser);
        return ResponseEntity.ok(updatedUser);
    }


    @GetMapping("/dashboard/stats")
    @Operation(summary = "Get user dashboard statistics", description = "Returns total users, events, reports, and alerts")
    public ResponseEntity<?> getDashboardStats() {
        long totalUsers = userService.countAllUsers(); // You need to implement this
        long umugandaEvents = userService.countUmugandaEvents(); // Implement this if applicable
        long healthReports = userService.countHealthReports();   // Implement this if applicable
        long activeAlerts = userService.countActiveAlerts(); // Already in your service?

        return ResponseEntity.ok(Map.of(
                "totalUsers", totalUsers,
                "umugandaEvents", umugandaEvents,
                "healthReports", healthReports,
                "activeAlerts", activeAlerts
        ));
    }




}

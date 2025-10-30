package com.fulda.sahaj.demo.Users.Controllers;

import com.fulda.sahaj.demo.Users.Models.User;
import com.fulda.sahaj.demo.Users.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userService.findUserById(id);
    }

    @PostMapping("/users")
    public User createUser(
            @RequestParam Integer id,
            @RequestParam String firstname,
            @RequestParam String lastname,
            @RequestParam String email) {
        User user = new User(id, firstname, lastname, email);
        return userService.addUser(user);
    }
}

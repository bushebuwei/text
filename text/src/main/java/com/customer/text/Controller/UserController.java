package com.customer.text.Controller;


import com.customer.text.entity.User;
import com.customer.text.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/id")
    public User getUserById(@RequestParam() Long id) {
        User userList = userService.getUserById(id);
        if (userList == null) {
            return null;
        }
        return userList;
    }
}

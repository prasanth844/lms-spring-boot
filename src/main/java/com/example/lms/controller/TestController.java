package com.example.lms.controller;
import com.example.lms.model.User;
import com.example.lms.service.UserService;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    private final UserService userService;

    public TestController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("test-user")

    public String testuser() {
        User user = new User(
                "Manikanta Prasanth",
                "maniprasanth1122@gmail.com",
                "12345678",
                "Graduate"
        );
        userService.saveUser(user);
        return "User Saved Successfully";
    }
}

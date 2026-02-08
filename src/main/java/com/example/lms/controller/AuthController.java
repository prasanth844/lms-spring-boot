package com.example.lms.controller;
import com.example.lms.model.User;
import com.example.lms.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }
    //show register page
    @GetMapping("/register")
    public String showRegisterPage(Model model){
        model.addAttribute("user",new User());
        return "register";
    }

    //handle register form submit
    @PostMapping("/register")
    public String registerUser(User user){
        user.setRole("STUDENT");
        userService.saveUser(user);
        return "redirect:/login";
    }

    //login logic code

    @GetMapping("/login")
    public String showLoginPage(){
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(
            @org.springframework.web.bind.annotation.RequestParam String email,
            @org.springframework.web.bind.annotation.RequestParam String password,
            Model model, HttpSession session){
        User user = userService.findByEmail(email);

        if(user == null){
            model.addAttribute("error","user not found");
            return "login";
        }
        if(!user.getPassword().equals(password)){
            model.addAttribute("error","Invalid Password");
            return "login";
        }
        session.setAttribute("loggedUser",user);
        //login success
        return "redirect:/dashboard";
    }
    //logout feature
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
}

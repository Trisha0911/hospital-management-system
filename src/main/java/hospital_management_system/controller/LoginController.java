package hospital_management_system.controller;

import hospital_management_system.model.User;
import hospital_management_system.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    // Login Page

    @GetMapping("/")
    public String loginPage() {

        return "login";
    }

    // Login Process

    @PostMapping("/login")
    public String login(

            @RequestParam String username,

            @RequestParam String password,

            Model model) {

        User user =
                userRepository.findByUsername(username);

        if(user != null
                && user.getPassword().equals(password)) {

            return "redirect:/dashboard";
        }

        model.addAttribute("error",
                "Invalid Username or Password");

        return "login";
    }

    // Signup Page

    @GetMapping("/signup")
    public String signupPage(Model model) {

        model.addAttribute("user",
                new User());

        return "signup";
    }

    // Save User

    @PostMapping("/register")
    public String registerUser(

            @ModelAttribute User user,

            Model model) {

        User existingUser =
                userRepository
                        .findByUsername(user.getUsername());

        if(existingUser != null) {

            model.addAttribute("error",
                    "Username already exists");

            return "signup";
        }

        userRepository.save(user);

        model.addAttribute("success",
                "Registration Successful");

        return "login";
    }
}
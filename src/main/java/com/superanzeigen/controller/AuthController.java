package com.superanzeigen.controller;
import com.superanzeigen.model.User;
import com.superanzeigen.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class AuthController {
    private final UserRepository repo;
    public AuthController(UserRepository repo){this.repo=repo;}
    @GetMapping("/login") public String loginPage(){ return "login"; }
    @PostMapping("/login") public String login(@RequestParam String email, @RequestParam String password, HttpSession session, Model model){
        var user = repo.findByEmail(email);
        if(user.isPresent() && user.get().getPassword().equals(password)){
            session.setAttribute("user", user.get());
            return "redirect:/";
        }
        model.addAttribute("error","Falsche E-Mail oder Passwort");
        return "login";
    }
    @PostMapping("/register") public String register(@RequestParam String name, @RequestParam String email, @RequestParam String password, HttpSession session){
        if(repo.findByEmail(email).isPresent()) return "redirect:/login?error=exists";
        User u = new User(); u.setName(name); u.setEmail(email); u.setPassword(password);
        repo.save(u); session.setAttribute("user", u);
        return "redirect:/";
    }
    @GetMapping("/logout") public String logout(HttpSession session){ session.invalidate(); return "redirect:/"; }
}
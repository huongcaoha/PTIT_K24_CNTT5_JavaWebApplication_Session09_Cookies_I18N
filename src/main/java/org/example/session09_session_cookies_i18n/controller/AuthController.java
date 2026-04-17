package org.example.session09_session_cookies_i18n.controller;

import jakarta.servlet.http.HttpSession;
import org.example.session09_session_cookies_i18n.model.dto.UserLoginDTO;
import org.example.session09_session_cookies_i18n.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("userLoginDTO",new UserLoginDTO());
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@ModelAttribute("userLoginDTO") UserLoginDTO  userLoginDTO, Model model, HttpSession session) {
        boolean rsLogin = authService.handleLogin(userLoginDTO);
        if(rsLogin){
            session.setAttribute("username",userLoginDTO.getUsername());
            return "redirect:/";
        }

        model.addAttribute("userLoginDTO",userLoginDTO);
        model.addAttribute("error","Username or password is incorrect.");
        return "login";
    }
}

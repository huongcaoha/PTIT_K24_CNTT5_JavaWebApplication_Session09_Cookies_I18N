package org.example.session09_session_cookies_i18n.controller;

import jakarta.servlet.http.HttpSession;
import org.example.session09_session_cookies_i18n.model.dto.UserLoginDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")

public class HomeController {

    @GetMapping
    public String index(HttpSession httpSession, Model model)
    {
        if(httpSession.getAttribute("username") !=null ){
            model.addAttribute("username",httpSession.getAttribute("username"));
            return "home";
        }
        model.addAttribute("userLoginDTO",new UserLoginDTO());
        return "redirect:/auth/login";

    }

}

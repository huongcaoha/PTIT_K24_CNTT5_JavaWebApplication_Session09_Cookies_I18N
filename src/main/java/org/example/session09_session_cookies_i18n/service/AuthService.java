package org.example.session09_session_cookies_i18n.service;

import org.example.session09_session_cookies_i18n.model.dto.UserLoginDTO;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
public class AuthService {

    public boolean handleLogin(UserLoginDTO userLoginDTO) {
        return userLoginDTO.getUsername().equals("admin") && userLoginDTO.getPassword().equals("admin123");
    }
}

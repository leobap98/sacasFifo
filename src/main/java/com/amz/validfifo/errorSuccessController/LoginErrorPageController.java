package com.amz.validfifo.errorSuccessController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginErrorPageController {

    @GetMapping("/login-error")
    public String loginError() {
        return "pagina-login-driver-error";
    }
}

package com.amz.validfifo.errorSuccessController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegisterBagSuccessPageController {

    @GetMapping("/register-bag-success")
    public String registerBagSuccessPage() {
        return "register-bag-success";
    }
}

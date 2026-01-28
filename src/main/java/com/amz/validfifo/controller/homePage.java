package com.amz.validfifo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class homePage {

    // Load the home page
    @GetMapping("/home")
    public String homePage() {
        return "home";
    }

    // Get the selected button and redirects the page.
    @PostMapping("/home-action")
    public String homeAction(
            @RequestParam("button") int button,
            RedirectAttributes redirectAttributes
    ) {
        // Redirect to validate Driver Sending the button value
        redirectAttributes.addFlashAttribute("button", button);
        return "redirect:/login-driver";
    }
}

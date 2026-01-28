package com.amz.validfifo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginDriverPageController {

    // Button selected from home page
    private int button;

    // Show html and define button value.
    @GetMapping("/login-driver")
    public String showHtml(@ModelAttribute("button") Integer button) {
        this.button = button;
        return "pagina-login-driver";
    }

    // Get the driverLogin and validate with ddbb
    @PostMapping("/login")
    public String loginDriver(
            @RequestParam("driver-login") String driverLogin,
            RedirectAttributes redirectAttributes
    ) {

        boolean response = validateDriver(driverLogin);

        // If valid redirect to the bag page, if !valid redirect to an error page.
        if (response) {
            redirectAttributes.addFlashAttribute("driverLogin", driverLogin);
            redirectAttributes.addFlashAttribute("button", button);
            return "redirect:/register-bag";
        } else {
            return "redirect:/login-error";
        }
    }

    private Boolean validateDriver(String driverLogin) {
        // Create instance of restTemplate
        RestTemplate restTemplate = new RestTemplate();

        // Get to driverRestController
        String url = "http://localhost:8080/api/v1/validate/"+driverLogin;
        Boolean response;

        // Making sure response gets a result.
        try {
            response = restTemplate.getForObject(url, Boolean.class);
        } catch (HttpClientErrorException e) {
            response = false;
        }

        return response;
    }


}

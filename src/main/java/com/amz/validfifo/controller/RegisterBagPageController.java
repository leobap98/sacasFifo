package com.amz.validfifo.controller;

import com.amz.validfifo.dto.DriverBagsDto;
import com.amz.validfifo.model.InProgress;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@Controller
public class RegisterBagPageController {

    private Long[] bagsId = new Long[5];
    private int index = 0;

    private String driverLogin;
    private int button;

    RestTemplate restTemplate = new RestTemplate();

    // Get the html and define driverLogin and button variables.
    @GetMapping("/register-bag")
    public String registerBag(
            @ModelAttribute("driverLogin") String driverLogin,
            @ModelAttribute("button") int button
    ) {
        this.driverLogin = driverLogin;
        this.button = button;
        return "register-bag";
    }

    // save the bags id in memory
    @PostMapping("/add-bag")
    public String addBag(@RequestParam("bagId") Long bagId) {
        bagsId[index] = bagId;
        index++;

        return "redirect:/register-bag-success"; // Podemos enviar el bagId a esta página y mostrarlo en el modelo en el futuro.
    }

    // check the value of button and saves bagsId or checks the bagsId
    @GetMapping("/add-bag-finish") // Este método debería ser un post pero por no modificar el html se quedara como get ya que el href hace un get.
    public String addBagFinishButton() {
       if (button == 1) {
           // Create process.
           boolean response = finishButtonCreateProcess();

           if (response) {
               return "redirect:/home";
           } else {
               return "Pagina de error aun no creada";
           }

       } else if (button == 2) {

           boolean response = finishButtonCheckProcess();

           if (response) {
               return "redirect:/home";
           } else {
               return "pagina de error aun no creada";
           }

       } else {
           return "pagina de error aun no creada";
       }
    }

    private boolean finishButtonCheckProcess() {
        // Remove null values from the Array
        checkNull();

        // Get the process from the ddbb with the driverLogin
        String url = "http://localhost:8080/api/v1/{driverLogin}";
        InProgress response = restTemplate.getForObject(url, InProgress.class, driverLogin);

        // Check if the driverlogin saved in memory equals driverLogin persisted
        if (!driverLogin.equals(response.getLoginDriver())) {
            throw new RuntimeException("driver login doesn't match");
        }

        // saving all the persisted bags id in a new array
        Long[] persistedBags = {
                response.getBag1(),
                response.getBag2(),
                response.getBag3(),
                response.getBag4(),
                response.getBag5()
        };

        // Saving de arrays in memory in a new variable.
        Long[] inMemoryBags = bagsId;

        // Sorting de arrays
        Arrays.sort(persistedBags);
        Arrays.sort(inMemoryBags);

        // Checkin if the arrays are equals
        boolean equals = Arrays.equals(persistedBags,inMemoryBags);

        // returning false if not equals, true if equals.
        if (!equals) {
            return false;
        } else {
            return true;
        }

    }

    private boolean finishButtonCreateProcess() {
        // Remove null values from the array
        checkNull();

        // Reset the array index (pointer)
        index = 0;

        // Creates a dto Entity with the driverId and array of bagsIds
        DriverBagsDto driverBagsDto = new DriverBagsDto(driverLogin, bagsId);

        // Post to the inProgressRestController (Creates an entry to the ddbb in_progress)
        String url = "http://localhost:8080/api/v1/create";
        ResponseEntity<Void> response;

        try {
            response = restTemplate.postForEntity(url, driverBagsDto, Void.class);
        } catch (Exception e) {
            return false;
        }

        // Check the status code of the response
        if (response.getStatusCode() == HttpStatus.CREATED) {
            return true;
        } else {
            return false;
        }
    }

    private void checkNull() {
        for (int i = 0; i< bagsId.length; i++) {
            if (bagsId[i] == null)
                bagsId[i] = 0L;
        }
    }



}

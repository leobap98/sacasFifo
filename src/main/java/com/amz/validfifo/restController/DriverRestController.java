package com.amz.validfifo.restController;

import com.amz.validfifo.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class DriverRestController {

    // Import Driverservice class
    private final DriverService driverService;

    @GetMapping("/validate/{loginDriver}")
    public ResponseEntity<Boolean> validateDriver(@PathVariable String loginDriver) {

        Boolean response = driverService.validateDriver(loginDriver);

        if (response) {
            return new ResponseEntity<>(Boolean.TRUE, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(Boolean.FALSE, HttpStatus.NOT_FOUND);
        }


    }
}

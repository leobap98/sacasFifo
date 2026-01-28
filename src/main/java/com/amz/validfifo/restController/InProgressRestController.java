package com.amz.validfifo.restController;

import com.amz.validfifo.dto.DriverBagsDto;
import com.amz.validfifo.model.InProgress;
import com.amz.validfifo.service.InProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class InProgressRestController {

    // Import InProgressService methods
    private final InProgressService inProgressService;

    // Create process
    @PostMapping("/create")
    public ResponseEntity<Void> createProcess(@RequestBody DriverBagsDto driverBagsDto) {
        // Create a process
        boolean processResponse = inProgressService.createProcess(driverBagsDto);

        // Check the processResponse to emit a response Entity
        if (processResponse) {
            return new ResponseEntity<>(HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Get process
    @GetMapping("/{driverLogin}")
    public ResponseEntity<InProgress> getProcess(@PathVariable("driverLogin") String driverLogin) {
        InProgress response = inProgressService.getProcess(driverLogin);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

}

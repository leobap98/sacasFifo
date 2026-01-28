package com.amz.validfifo.service;

import com.amz.validfifo.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DriverService {

    // Import driverRepository interface
    private final DriverRepository driverRepository;

    // Validate if the driver login exists
    public Boolean validateDriver(String driverLogin) {

        // Checks if exist an entry with the driverLogin given
        return driverRepository.existsById(driverLogin);
    }
}

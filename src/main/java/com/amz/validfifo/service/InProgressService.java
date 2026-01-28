package com.amz.validfifo.service;

import com.amz.validfifo.dto.DriverBagsDto;
import com.amz.validfifo.model.InProgress;
import com.amz.validfifo.repository.InProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InProgressService {

    // Import inProgressRepository interface
    private final InProgressRepository inProgressRepository;


    public boolean createProcess(DriverBagsDto dto) {
        // Instance of new progress
        InProgress inProgress = InProgress.builder()
                .loginDriver(dto.driverId())
                .bag1(dto.bags()[0])
                .bag2(dto.bags()[1])
                .bag3(dto.bags()[2])
                .bag4(dto.bags()[3])
                .bag5(dto.bags()[4])
                .startDateTime(LocalDateTime.now())
                .build();
        // Save to the database
        InProgress newProcess = inProgressRepository.save(inProgress);

        // Check if we save the object
        if (newProcess.getProcessId() != null) {
            return Boolean.TRUE;
        } else {
            return Boolean.FALSE;
        }
    }

    public InProgress getProcess(String driverLogin) {
        InProgress response = inProgressRepository.findByLoginDriver(driverLogin);

        if (response != null) {
            return response;
        }

        throw new RuntimeException();
    }
}

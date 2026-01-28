package com.amz.validfifo.repository;

import com.amz.validfifo.model.InProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Observable;

@Repository
public interface InProgressRepository extends JpaRepository<InProgress, Long> {

    InProgress findByLoginDriver(String loginDriver);
}

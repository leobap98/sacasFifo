package com.amz.validfifo.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "in_progress")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class InProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long processId;

    @Column(nullable = false, unique = true, name = "login_driver")
    String loginDriver;

    @Column(unique = true, name = "bag_1")
    Long bag1;

    @Column(unique = true, name = "bag_2")
    Long bag2;

    @Column(unique = true, name = "bag_3")
    Long bag3;

    @Column(unique = true, name = "bag_4")
    Long bag4;

    @Column(unique = true, name = "bag_5")
    Long bag5;

    @Column(nullable = false, name = "start_date_time")
    LocalDateTime startDateTime;

    public InProgress(String s, Long bag, Long bag1, Long bag2, Long bag3, Long bag4, LocalDateTime now) {
    }
}

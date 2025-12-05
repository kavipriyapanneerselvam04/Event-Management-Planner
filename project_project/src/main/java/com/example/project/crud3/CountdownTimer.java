package com.example.project.crud3;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "countdown_timers")
public class CountdownTimer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timerID")
    private Long timerID;

    @Column(name = "eventID", nullable = false)
    private Long eventID;

    @Column(name = "remainingTime")
    private Long remainingTime; // in seconds

    @Column(name = "status")
    private String status; // e.g., "Running", "Stopped", "Reset"
}

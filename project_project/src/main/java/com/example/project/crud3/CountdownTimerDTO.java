package com.example.project.crud3;

import lombok.Data;

@Data
public class CountdownTimerDTO {
    private Long eventID;
    private Long remainingTime;
    private String status;
}

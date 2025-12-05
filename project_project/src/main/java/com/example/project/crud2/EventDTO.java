package com.example.project.crud2;

import lombok.Data;

@Data
public class EventDTO {
    private String eventName;
    private String eventDate;
    private String eventTime;
    private Long userID;
    private String countdownLink;
    private String customizationOptions;
    private String category;
    private boolean isRecurring;
}

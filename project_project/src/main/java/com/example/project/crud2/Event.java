package com.example.project.crud2;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "eventID")
    private Long eventID;

    @Column(name = "eventName", nullable = false)
    private String eventName;

    @Column(name = "eventDate", nullable = false)
    private String eventDate;

    @Column(name = "eventTime", nullable = false)
    private String eventTime;

    @Column(name = "userID", nullable = false)
    private Long userID;

    @Column(name = "countdownLink")
    private String countdownLink;

    @Column(name = "customizationOptions")
    private String customizationOptions;

    @Column(name = "category")
    private String category;

    @Column(name = "isRecurring")
    private boolean isRecurring;
}

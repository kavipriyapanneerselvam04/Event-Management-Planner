package com.example.project.crud6;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "feedbacks")
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feedbackID")
    private Long feedbackID;

    @Column(name = "userID", nullable = false)
    private Long userID;

    @Column(name = "feedbackText", nullable = false)
    private String feedbackText;

    @Column(name = "submissionDate")
    private LocalDateTime submissionDate;
}

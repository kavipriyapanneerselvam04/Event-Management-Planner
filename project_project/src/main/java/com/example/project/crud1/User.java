
package com.example.project.crud1;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userID")
    private Long userID;
    
    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "registrationDate",nullable = false)
    private LocalDateTime registrationDate;

    @Column(name = "profilePicture")
    private String profilePicture;
    
    @Column(name = "timezone", nullable = false)
    private String timezone; 
   
}

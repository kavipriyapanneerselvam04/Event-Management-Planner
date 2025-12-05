package com.example.project.crud1;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserDTO {
    private String username;
    private String password;
    private String email;
    private LocalDateTime registrationDate;
    private String profilePicture;
    private String timezone;
}

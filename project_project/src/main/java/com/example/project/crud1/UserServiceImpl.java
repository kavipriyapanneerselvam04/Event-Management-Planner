

package com.example.project.crud1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    
    private boolean isValidTimeZone(String timezone) {
        return timezone != null && ZoneId.getAvailableZoneIds().contains(timezone);
    }

    @Override
    public String register(UserDTO userDTO) {
        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            return "Error: Username already exists!";
        }

        if (!isValidTimeZone(userDTO.getTimezone())) {
            return "Error: Invalid Timezone!";
        }

        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setEmail(userDTO.getEmail());
        user.setRegistrationDate(userDTO.getRegistrationDate());
        user.setProfilePicture(userDTO.getProfilePicture());
        user.setTimezone(userDTO.getTimezone()); 

        userRepository.save(user);

        try {
            emailService.sendEmail(user.getEmail(), "Welcome!", "Thank you for registering!");
        } catch (Exception e) {
            System.out.println("Email Error: " + e.getMessage());
        }

        return "User registered successfully";
    }

    @Override
    public Optional<User> login(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.filter(u -> u.getPassword().equals(password));
    }

    @Override
    public String updateProfile(Long userID, UserDTO userDTO) {
        Optional<User> existingUser = userRepository.findById(userID);
        if (existingUser.isPresent()) {
            if (!isValidTimeZone(userDTO.getTimezone())) {
                return "Error: Invalid Timezone!";
            }

            User updatedUser = existingUser.get();
            updatedUser.setUsername(userDTO.getUsername());
            updatedUser.setPassword(userDTO.getPassword());
            updatedUser.setEmail(userDTO.getEmail());
            updatedUser.setProfilePicture(userDTO.getProfilePicture());
            updatedUser.setTimezone(userDTO.getTimezone()); 

            userRepository.save(updatedUser);

            emailService.sendEmail(updatedUser.getEmail(), "Profile Updated", 
                    "Hello " + updatedUser.getUsername() + ",\n\nYour profile has been updated.");

            return "Profile updated successfully";
        }
        return "User not found";
    }

    @Override
    public String deleteUser(Long userID) {
        if (userRepository.existsById(userID)) {
            userRepository.deleteById(userID);
            return "User deleted successfully";
        }
        return "User not found";
    }

    @Override
    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Override
    public List<User> getUsersStartingWith(String prefix) {
        return userRepository.findByUsernameStartingWith(prefix);
    }

    @Override
    public List<User> getUsersEndingWith(String suffix) {
        return userRepository.findByUsernameEndingWith(suffix);
    }

    @Override
    public List<User> getUsersContaining(String keyword) {
        return userRepository.findByUsernameContaining(keyword);
    }
}

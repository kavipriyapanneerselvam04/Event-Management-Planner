
package com.example.project.crud1;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface UserService {
    String register(UserDTO userDTO);
    Optional<User> login(String username, String password);
    String updateProfile(Long userID, UserDTO userDTO);
    String deleteUser(Long id);
    Page<User> getAllUsers(Pageable pageable);
    List<User> getUsersStartingWith(String prefix);
    List<User> getUsersEndingWith(String suffix);
    List<User> getUsersContaining(String keyword);
}

package com.example.project.crud1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.time.ZoneId;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/users")
@CrossOrigin(allowedHeaders = "*")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public String registerUser(@RequestBody UserDTO userDTO) {
        return userService.register(userDTO);
    }

    @PostMapping("/login")
    public Optional<User> loginUser(@RequestParam String username, @RequestParam String password) {
        return userService.login(username, password);
    }

    @PutMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        return userService.updateProfile(id, userDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/all")
    public Page<User> getAllUsers(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "5") int size) {
        return userService.getAllUsers(PageRequest.of(page, size));
    }

    @GetMapping("/startsWith/{prefix}")
    public List<User> getUsersStartingWith(@PathVariable String prefix) {
        return userService.getUsersStartingWith(prefix);
    }

    @GetMapping("/endsWith/{suffix}")
    public List<User> getUsersEndingWith(@PathVariable String suffix) {
        return userService.getUsersEndingWith(suffix);
    }

    @GetMapping("/contains/{keyword}")
    public List<User> getUsersContaining(@PathVariable String keyword) {
        return userService.getUsersContaining(keyword);
    }

    @GetMapping("/timezone")
    public String getServerTimezone() {
        return "Current Server Timezone: " + ZoneId.systemDefault();
    }
}

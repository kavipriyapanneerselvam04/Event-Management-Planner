package com.example.project.crud5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/admins")
@CrossOrigin(allowedHeaders = "*")
public class AdminController {
    
    @Autowired
    private AdminService adminService;

    @PostMapping("/register")
    public String registerAdmin(@RequestBody AdminDTO adminDTO) {
        return adminService.registerAdmin(adminDTO);
    }

    @PostMapping("/login")
    public Optional<Admin> loginAdmin(@RequestParam String username, @RequestParam String password) {
        return adminService.loginAdmin(username, password);
    }

    @PutMapping("/update/{id}")
    public String updateAdmin(@PathVariable Long id, @RequestBody AdminDTO adminDTO) {
        return adminService.updateAdmin(id, adminDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Long id) {
        return adminService.deleteAdmin(id);
    }

    @GetMapping("/all")
    public Page<Admin> getAllAdmins(Pageable pageable) {
        return adminService.getAllAdmins(pageable);
    }

    @GetMapping("/search")
    public Page<Admin> searchAdmins(@RequestParam String keyword, Pageable pageable) {
        return adminService.searchAdmins(keyword, pageable);
    }

    @GetMapping("/searchExclude")
    public Page<Admin> searchAdminsExcluding(@RequestParam String keyword, Pageable pageable) {
        return adminService.searchAdminsExcluding(keyword, pageable);
    }
}

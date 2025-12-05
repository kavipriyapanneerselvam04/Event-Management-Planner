package com.example.project.crud5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private AdminRepository adminRepository;

    @Override
    public String registerAdmin(AdminDTO adminDTO) {
        Admin admin = new Admin();
        admin.setUsername(adminDTO.getUsername());
        admin.setPassword(adminDTO.getPassword());
        adminRepository.save(admin);
        return "Admin registered successfully.";
    }

    @Override
    public Optional<Admin> loginAdmin(String username, String password) {
        Optional<Admin> admin = adminRepository.findAll()
                .stream()
                .filter(a -> a.getUsername().equals(username) && a.getPassword().equals(password))
                .findFirst();
        return admin;
    }

    @Override
    public String updateAdmin(Long adminID, AdminDTO adminDTO) {
        Optional<Admin> existingAdmin = adminRepository.findById(adminID);
        if (existingAdmin.isPresent()) {
            Admin admin = existingAdmin.get();
            admin.setUsername(adminDTO.getUsername());
            admin.setPassword(adminDTO.getPassword());
            adminRepository.save(admin);
            return "Admin updated successfully.";
        }
        return "Admin not found.";
    }

    @Override
    public String deleteAdmin(Long adminID) {
        if (adminRepository.existsById(adminID)) {
            adminRepository.deleteById(adminID);
            return "Admin deleted successfully.";
        }
        return "Admin not found.";
    }

    @Override
    public Page<Admin> getAllAdmins(Pageable pageable) {
        return adminRepository.findAll(pageable);
    }

    @Override
    public Page<Admin> searchAdmins(String keyword, Pageable pageable) {
        return adminRepository.findByUsernameContaining(keyword, pageable);
    }

    @Override
    public Page<Admin> searchAdminsExcluding(String keyword, Pageable pageable) {
        return adminRepository.findByUsernameNotContaining(keyword, pageable);
    }
}

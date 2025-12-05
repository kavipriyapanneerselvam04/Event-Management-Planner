package com.example.project.crud5;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface AdminService {
    String registerAdmin(AdminDTO adminDTO);
    Optional<Admin> loginAdmin(String username, String password);
    String updateAdmin(Long adminID, AdminDTO adminDTO);
    String deleteAdmin(Long adminID);
    Page<Admin> getAllAdmins(Pageable pageable);
    Page<Admin> searchAdmins(String keyword, Pageable pageable);
    Page<Admin> searchAdminsExcluding(String keyword, Pageable pageable);
}

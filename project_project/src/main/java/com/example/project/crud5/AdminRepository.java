package com.example.project.crud5;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    Page<Admin> findAll(Pageable pageable);
    Page<Admin> findByUsernameContaining(String keyword, Pageable pageable);
    Page<Admin> findByUsernameNotContaining(String keyword, Pageable pageable);
}

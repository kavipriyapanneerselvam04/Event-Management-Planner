package com.example.project.crud3;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface CountdownTimerRepository extends JpaRepository<CountdownTimer, Long> {
    
    Optional<CountdownTimer> findByEventID(Long eventID);

    
    Page<CountdownTimer> findAll(Pageable pageable);

    
    List<CountdownTimer> findByStatusStartingWith(String prefix);
    List<CountdownTimer> findByStatusEndingWith(String suffix);
    List<CountdownTimer> findByStatusContaining(String keyword);
    List<CountdownTimer> findByStatusNot(String status);
}


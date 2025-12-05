package com.example.project.crud2;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

   
    Page<Event> findAll(Pageable pageable);

    
    Page<Event> findByUserID(Long userID, Pageable pageable);

    
    Page<Event> findByCategory(String category, Pageable pageable);


    List<Event> findByEventNameStartingWith(String prefix);
    List<Event> findByEventNameEndingWith(String suffix);
    List<Event> findByEventNameContaining(String keyword);
}

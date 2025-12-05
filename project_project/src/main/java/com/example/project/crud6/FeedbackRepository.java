package com.example.project.crud6;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    
    Page<Feedback> findAll(Pageable pageable);

   
    @Query("SELECT f FROM Feedback f WHERE f.feedbackID = :id")
    Optional<Feedback> findFeedbackById(Long id);

   
    @Modifying
    @Transactional
    @Query("UPDATE Feedback f SET f.feedbackText = :feedbackText WHERE f.feedbackID = :id")
    void updateFeedbackText(Long id, String feedbackText);
}

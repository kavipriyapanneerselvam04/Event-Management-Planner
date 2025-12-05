package com.example.project.crud6;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface FeedbackService {
    String submitFeedback(FeedbackDTO feedbackDTO);
    Page<Feedback> getAllFeedbacks(Pageable pageable);
    Optional<Feedback> getFeedbackById(Long feedbackID);
    String updateFeedback(Long feedbackID, FeedbackDTO feedbackDTO);
    String deleteFeedback(Long feedbackID);
}

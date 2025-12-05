package com.example.project.crud6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

import jakarta.transaction.Transactional;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    
    @Override
    public String submitFeedback(FeedbackDTO feedbackDTO) {
        Feedback feedback = new Feedback();
        feedback.setUserID(feedbackDTO.getUserID());
        feedback.setFeedbackText(feedbackDTO.getFeedbackText());
        feedback.setSubmissionDate(LocalDateTime.now());
        feedbackRepository.save(feedback);
        return "Feedback submitted successfully.";
    }

   
    @Override
    public Page<Feedback> getAllFeedbacks(Pageable pageable) {
        return feedbackRepository.findAll(pageable);
    }

    
    @Override
    public Optional<Feedback> getFeedbackById(Long feedbackID) {
        return feedbackRepository.findFeedbackById(feedbackID);
    }

    
    @Override
    @Transactional
    public String updateFeedback(Long feedbackID, FeedbackDTO feedbackDTO) {
        if (feedbackRepository.existsById(feedbackID)) {
            feedbackRepository.updateFeedbackText(feedbackID, feedbackDTO.getFeedbackText());
            return "Feedback updated successfully.";
        }
        return "Feedback not found.";
    }

    
    @Override
    public String deleteFeedback(Long feedbackID) {
        if (feedbackRepository.existsById(feedbackID)) {
            feedbackRepository.deleteById(feedbackID);
            return "Feedback deleted successfully.";
        }
        return "Feedback not found.";
    }
}

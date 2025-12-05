package com.example.project.crud6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/feedbacks")
@CrossOrigin(allowedHeaders = "*")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

  
    @PostMapping("/submit")
    public String submitFeedback(@RequestBody FeedbackDTO feedbackDTO) {
        return feedbackService.submitFeedback(feedbackDTO);
    }

  
    @GetMapping("/all")
    public Page<Feedback> getAllFeedbacks(Pageable pageable) {
        return feedbackService.getAllFeedbacks(pageable);
    }

   
    @GetMapping("/{id}")
    public Optional<Feedback> getFeedbackById(@PathVariable Long id) {
        return feedbackService.getFeedbackById(id);
    }

   
    @PutMapping("/update/{id}")
    public String updateFeedback(@PathVariable Long id, @RequestBody FeedbackDTO feedbackDTO) {
        return feedbackService.updateFeedback(id, feedbackDTO);
    }

   
    @DeleteMapping("/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        return feedbackService.deleteFeedback(id);
    }
}

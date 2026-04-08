package com.example.feedback;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/feedback")
public class FeedbackController {

    // Record for immutable data handling
    public record FeedbackRequest(
        @NotBlank(message = "User identification is required") 
        String userId,
        
        @NotBlank(message = "Comment cannot be empty")
        @Size(min = 10, max = 1000, message = "Comment must be between 10 and 1000 characters") 
        String comment,
        
        @Min(1) @Max(5) 
        int rating
    ) {}

    @PostMapping
    public ResponseEntity<String> submitFeedback(@Valid @RequestBody FeedbackRequest request) {
        // Logic: Here you would typically call a Repository to save to a DB
        // For Java 25, you might use Scoped Values for user context if needed.
        System.out.println("Processing feedback from: " + request.userId());
        
        return ResponseEntity.status(201).body("Feedback stored successfully");
    }
}
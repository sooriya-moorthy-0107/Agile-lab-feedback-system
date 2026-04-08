package com.example.feedback;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FeedbackController.class)
class FeedbackValidationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Should fail when rating is out of bounds (e.g., 99)")
    void validateRatingRange() throws Exception {
        String badJson = """
            {
                "userId": "user_001",
                "comment": "This is a long enough comment for validation.",
                "rating": 99
            }
            """;

        mockMvc.perform(post("/api/v1/feedback")
                .contentType(MediaType.APPLICATION_JSON)
                .content(badJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Should pass when data is valid")
    void validateSuccess() throws Exception {
        String goodJson = """
            {
                "userId": "user_001",
                "comment": "The service was quite exceptional!",
                "rating": 5
            }
            """;

        mockMvc.perform(post("/api/v1/feedback")
                .contentType(MediaType.APPLICATION_JSON)
                .content(goodJson))
                .andExpect(status().isCreated());
    }
}
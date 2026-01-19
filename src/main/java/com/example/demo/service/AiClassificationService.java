package com.example.demo.service;

import com.example.demo.model.ClassificationResponse;
import org.springframework.stereotype.Service;

@Service
public class AiClassificationService {

    public ClassificationResponse classify(String text) {
        String t = text.toLowerCase();
        String category = "Other";
        double confidence = 0.6;

        if (t.contains("unhappy") || t.contains("complaint") || t.contains("bad")) {
            category = "Complaint";
            confidence = 0.85;
        } else if (t.contains("how") || t.contains("what") || t.contains("when")) {
            category = "Query";
            confidence = 0.8;
        } else if (t.contains("good") || t.contains("great") || t.contains("thank")) {
            category = "Feedback";
            confidence = 0.75;
        }

        return new ClassificationResponse(category, confidence);
    }
}

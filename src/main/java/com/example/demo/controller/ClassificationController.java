package com.example.demo.controller;

import com.example.demo.model.ClassificationRequest;
import com.example.demo.model.ClassificationResponse;
import com.example.demo.service.AiClassificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ClassificationController {

    private final AiClassificationService service;

    public ClassificationController(AiClassificationService service) {
        this.service = service;
    }

    @PostMapping("/classify")
    public ClassificationResponse classify(@RequestBody ClassificationRequest request) {
        return service.classify(request.getText());
    }
}

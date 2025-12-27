package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feedbacks")
public class FeedbackController {

    @GetMapping("/{id}")
    public String getFeedback(@PathVariable Long id) {
        return "feedback";
    }
}

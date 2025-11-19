package com.example.userfeedback.controller;

import com.example.userfeedback.repository.FeedbackRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FeedbackStarsController {

    private final FeedbackRepository feedbackRepo;

    public FeedbackStarsController(FeedbackRepository feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }

    @GetMapping("/feedback/count")
    public String feedbackCount(Model model) {

        long total = feedbackRepo.countTotalFeedbacks();
        Double avg = feedbackRepo.findAverageRating();

        model.addAttribute("totalFeedbacks", total);
        model.addAttribute("averageRating", avg == null ? 0 : avg);

        return "feedback-count";
    }
}

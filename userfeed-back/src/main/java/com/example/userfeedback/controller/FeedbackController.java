package com.example.userfeedback.controller;

import com.example.userfeedback.model.AppUser;
import com.example.userfeedback.model.Feedback;
import com.example.userfeedback.repository.FeedbackRepository;
import com.example.userfeedback.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FeedbackController {

    private final FeedbackRepository feedbackRepo;
    private final UserRepository userRepo;

    public FeedbackController(FeedbackRepository feedbackRepo, UserRepository userRepo) {
        this.feedbackRepo = feedbackRepo;
        this.userRepo = userRepo;
    }

    @GetMapping("/feedback/form")
    public String showForm(
            @RequestParam(value = "loginSuccess", required = false) String loginSuccess,
            @RequestParam(value = "saved", required = false) String saved,
            Model model) {

        if (loginSuccess != null) {
            model.addAttribute("successMessage", "Login Successful!");
        }

        if (saved != null) {
            model.addAttribute("successMessage", "Feedback Submitted Successfully!");
        }

        return "feedback-form";
    }

    @PostMapping("/feedback/save")
    public String saveFeedback(@RequestParam String message,
                               @RequestParam int rating,
                               Authentication auth) {

        AppUser user = userRepo.findByUsername(auth.getName());

        Feedback fb = new Feedback();
        fb.setMessage(message);
        fb.setRating(rating);
        fb.setUser(user);

        feedbackRepo.save(fb);

        return "redirect:/feedback/form?saved=true";
    }

    @GetMapping("/feedback/list")
    public String listUserFeedback(Model model, Authentication auth) {

        String username = auth.getName();
        AppUser user = userRepo.findByUsername(username);

        model.addAttribute("feedbackList", feedbackRepo.findByUser(user));

        return "feedback-list";
    }
}

package com.example.userfeedback.repository;

import com.example.userfeedback.model.AppUser;
import com.example.userfeedback.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByUser(AppUser user);

    @Query("SELECT AVG(f.rating) FROM Feedback f")
    Double findAverageRating();

    @Query("SELECT COUNT(f) FROM Feedback f")
    long countTotalFeedbacks();
}

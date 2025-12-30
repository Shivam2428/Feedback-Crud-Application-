package com.example.feedbackcrud;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/feedbacks")
public class FeedbackController {

    private final FeedbackRepository repo;

    public FeedbackController(FeedbackRepository repo) {
        this.repo = repo;
    }

    // READ ALL
    @GetMapping
    public List<Feedback> getAll() {
        return repo.findAll();
    }

    // CREATE
    @PostMapping
    public String addFeedback(@RequestBody Feedback feedback) {
        repo.save(feedback);
        return "Feedback added successfully";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Feedback deleted!";
        }
        return "Feedback not found!";
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateFeedback(@PathVariable int id,
                                 @RequestBody Feedback updatedFeedback) {

        return repo.findById(id)
                .map(feedback -> {
                    feedback.setUserName(updatedFeedback.getUserName());
                    feedback.setMessage(updatedFeedback.getMessage());
                    repo.save(feedback);
                    return "Feedback updated successfully";
                })
                .orElse("Feedback not updated");
    }
}


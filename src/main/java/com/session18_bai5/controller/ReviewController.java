package com.session18_bai5.controller;

import com.session18_bai5.dto.ReviewRequest;
import com.session18_bai5.dto.ReviewResponse;
import com.session18_bai5.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/reviews")
    public ResponseEntity<ReviewResponse> addReview(@RequestBody ReviewRequest request,
                                                     Authentication authentication) {
        String username = authentication.getName();
        ReviewResponse response = reviewService.addReview(username, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/{id}/reviews")
    public ResponseEntity<List<ReviewResponse>> getProductReviews(@PathVariable Long id) {
        List<ReviewResponse> reviews = reviewService.getReviewsByProduct(id);
        return ResponseEntity.ok(reviews);
    }
}

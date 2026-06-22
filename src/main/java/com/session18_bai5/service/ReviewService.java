package com.session18_bai5.service;

import com.session18_bai5.dto.ReviewRequest;
import com.session18_bai5.dto.ReviewResponse;
import com.session18_bai5.entity.Order;
import com.session18_bai5.entity.Product;
import com.session18_bai5.entity.Review;
import com.session18_bai5.entity.User;
import com.session18_bai5.repository.OrderRepository;
import com.session18_bai5.repository.ProductRepository;
import com.session18_bai5.repository.ReviewRepository;
import com.session18_bai5.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public ReviewService(ReviewRepository reviewRepository, UserRepository userRepository,
                         ProductRepository productRepository, OrderRepository orderRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public ReviewResponse addReview(String username, ReviewRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        List<Order> orders = orderRepository.findByUserIdAndProductId(user.getId(), product.getId());
        if (orders.isEmpty()) {
            throw new RuntimeException("You can only review products you have purchased");
        }

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setCreatedDate(LocalDateTime.now());

        Review saved = reviewRepository.save(review);

        return new ReviewResponse(saved.getId(), user.getUsername(),
                saved.getRating(), saved.getComment(), saved.getCreatedDate());
    }

    public List<ReviewResponse> getReviewsByProduct(Long productId) {
        List<Review> reviews = reviewRepository.findByProductId(productId);
        return reviews.stream()
                .map(r -> new ReviewResponse(r.getId(), r.getUser().getUsername(),
                        r.getRating(), r.getComment(), r.getCreatedDate()))
                .collect(Collectors.toList());
    }
}

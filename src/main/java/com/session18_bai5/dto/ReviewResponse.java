package com.session18_bai5.dto;

import java.time.LocalDateTime;

public class ReviewResponse {

    private Long id;
    private String username;
    private Integer rating;
    private String comment;
    private LocalDateTime createdDate;

    public ReviewResponse(Long id, String username, Integer rating, String comment, LocalDateTime createdDate) {
        this.id = id;
        this.username = username;
        this.rating = rating;
        this.comment = comment;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}

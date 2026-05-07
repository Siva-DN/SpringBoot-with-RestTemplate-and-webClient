package com.vcube.reviewservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.reviewservice.Entity.Review;
import com.vcube.reviewservice.Repository.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository repo;

    public Review saveReview(Review review) {
        return repo.save(review);
    }

    public List<Review> getReviewsByProductId(int productId) {
        return repo.findByProductId(productId);
    }
}
package com.vcube.reviewservice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.reviewservice.Entity.Review;
import com.vcube.reviewservice.service.ReviewService;

@RestController
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    private ReviewService service;

    @PostMapping
    public Review saveReview(@RequestBody Review review) {
        return service.saveReview(review);
    }

    @GetMapping("/product/{productId}")
    public List<Review> getReviews(@PathVariable int productId) {
        return service.getReviewsByProductId(productId);
    }
}

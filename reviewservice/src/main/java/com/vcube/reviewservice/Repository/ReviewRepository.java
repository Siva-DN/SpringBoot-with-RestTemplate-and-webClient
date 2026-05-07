package com.vcube.reviewservice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.reviewservice.Entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

    List<Review> findByProductId(int productId);
}

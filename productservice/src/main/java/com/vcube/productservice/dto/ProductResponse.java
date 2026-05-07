package com.vcube.productservice.dto;

import java.util.List;

import com.vcube.productservice.Entity.Product;

public class ProductResponse {

	private Product product;
    private List<Review> reviews;
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public List<Review> getReviews() {
		return reviews;
	}
	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}
    
    
    
    
    
}

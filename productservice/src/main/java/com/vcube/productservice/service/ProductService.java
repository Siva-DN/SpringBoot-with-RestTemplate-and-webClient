package com.vcube.productservice.service;

import java.util.Arrays;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.vcube.productservice.Entity.Product;
import com.vcube.productservice.Repository.ProductRepository;
import com.vcube.productservice.dto.ProductResponse;
import com.vcube.productservice.dto.Review;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	private ModelMapper modelMapper;

	public Product saveProduct(Product product) {
		return repo.save(product);
	}

	public ProductResponse getProduct(int id) {

		Product product = repo.findById(id).orElse(new Product());

//		ProductResponse productResponse = modelMapper.map(product, ProductResponse.class);

		Review[] reviewsArray = restTemplate.getForObject("http://localhost:8081/review/product/" + id, Review[].class);

		
		
		List<Review> reviews = reviewsArray != null ? Arrays.asList(reviewsArray) : List.of();
		ProductResponse response = new ProductResponse();
		response.setProduct(product);
		response.setReviews(reviews);

		return response;
	}
}

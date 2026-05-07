package com.vcube.productservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.productservice.Entity.Product;


@Repository 
public interface ProductRepository extends JpaRepository<Product, Integer> {
}

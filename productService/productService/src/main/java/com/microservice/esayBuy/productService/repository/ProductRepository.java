package com.microservice.esayBuy.productService.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.esayBuy.productService.entity.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {

}

package com.microservice.esayBuy.productService.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.microservice.esayBuy.productService.entity.Category;

public interface CategoryRepository extends JpaRepository<Category,UUID> {  
}

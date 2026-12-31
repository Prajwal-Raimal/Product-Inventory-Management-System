package com.pims.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pims.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findByNameContainingIgnoreCase(String name);

	List<Product> findByCategory(String category);

	List<Product> findByQuantity(Long quantity);

	List<Product> findByPrice(BigDecimal price);

	List<Product> findByStatus(String status);

}

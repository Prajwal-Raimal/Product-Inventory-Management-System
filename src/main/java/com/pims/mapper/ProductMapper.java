
package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.request.ProductRequest;
import com.ems.dto.response.ProductResponse;
import com.ems.entity.Product;

@Component
public class ProductMapper {

	// Convert ProductRequest into Product Entity
	public Product toEntity(ProductRequest request) {

		Product product = new Product();

		product.setName(request.getName());
		product.setCategory(request.getCategory());
		product.setQuantity(request.getQuantity());
		product.setPrice(request.getPrice());
		product.setStatus(request.getStatus());

		return product;
	}

	// Convert Product Entity into ProductResponse
	public ProductResponse toResponse(Product product) {

		ProductResponse response = new ProductResponse();

		response.setId(product.getId());
		response.setName(product.getName());
		response.setCategory(product.getCategory());
		response.setQuantity(product.getQuantity());
		response.setPrice(product.getPrice());
		response.setStatus(product.getStatus());
		response.setCreatedAt(product.getCreatedAt());
		response.setUpdatedAt(product.getUpdatedAt());

		return response;
	}
}

package com.pims.service;

import java.math.BigDecimal;
import java.util.List;

import com.pims.dto.request.ProductRequest;
import com.pims.dto.response.PageResponse;
import com.pims.dto.response.ProductResponse;

public interface ProductService {

	List<ProductResponse> getAllProducts();

	ProductResponse createProduct(ProductRequest productRequest);

	ProductResponse getProductById(Long id);

	ProductResponse updateProductById(Long id, ProductRequest productRequest);

	void deleteProductById(Long id);

	List<ProductResponse> getProductByName(String name);

	List<ProductResponse> getProductByCategory(String category);

	List<ProductResponse> getProductByQuantity(Long quantity);

	List<ProductResponse> getProductByPrice(BigDecimal price);

	List<ProductResponse> getProductByStatus(String status);

	List<ProductResponse> getAllProductsBySorting(String sortBy, String direction);

	PageResponse<ProductResponse> getAllProductsByPagination(int page, int size);

}

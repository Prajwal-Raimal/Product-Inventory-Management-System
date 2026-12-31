package com.pims.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pims.dto.request.ProductRequest;
import com.pims.dto.response.PageResponse;
import com.pims.dto.response.ProductResponse;
import com.pims.entity.Product;
import com.pims.execption.ResourceNotFoundException;
import com.pims.mapper.ProductMapper;
import com.pims.repository.ProductRepository;
import com.pims.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;
	private final ProductMapper productMapper;

	public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {

		this.productRepository = productRepository;
		this.productMapper = productMapper;
	}

	// Pagination
	@Override
	@Transactional(readOnly = true)
	public PageResponse<ProductResponse> getAllProductsByPagination(int page, int size) {

		Pageable pageable = PageRequest.of(page, size);

		Page<Product> productPages = productRepository.findAll(pageable);

		List<ProductResponse> productList = productPages.getContent().stream().map(productMapper::toResponse).toList();

		PageResponse<ProductResponse> pageResponse = new PageResponse<>();

		pageResponse.setContent(productList);
		pageResponse.setPageNumber(productPages.getNumber());
		pageResponse.setPageSize(productPages.getSize());
		pageResponse.setFirst(productPages.isFirst());
		pageResponse.setLast(productPages.isLast());
		pageResponse.setHasNext(productPages.hasNext());
		pageResponse.setHasPrevious(productPages.hasPrevious());

		return pageResponse;
	}

	// Sorting
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getAllProductsBySorting(String sortBy, String direction) {

		List<String> allowedFields = List.of("id", "name", "category", "quantity", "price", "status");

		if (!allowedFields.contains(sortBy)) {
			throw new IllegalArgumentException("Invalid sorting field: " + sortBy);
		}

		Sort sort;

		if ("asc".equalsIgnoreCase(direction)) {

			sort = Sort.by(sortBy).ascending();

		} else if ("desc".equalsIgnoreCase(direction)) {

			sort = Sort.by(sortBy).descending();

		} else {

			throw new IllegalArgumentException("Direction must be asc or desc");
		}

		// Secondary sorting by ID
		if (!"id".equals(sortBy)) {
			sort = sort.and(Sort.by("id").ascending());
		}

		List<Product> products = productRepository.findAll(sort);

		return products.stream().map(productMapper::toResponse).toList();
	}

	// Get all products
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getAllProducts() {

		List<Product> products = productRepository.findAll();

		return products.stream().map(productMapper::toResponse).toList();
	}

	// Create product
	@Override
	@Transactional
	public ProductResponse createProduct(ProductRequest productRequest) {

		Product product = productMapper.toEntity(productRequest);

		Product savedProduct = productRepository.save(product);

		return productMapper.toResponse(savedProduct);
	}

	// Get product by ID
	@Override
	@Transactional(readOnly = true)
	public ProductResponse getProductById(Long id) {

		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

		return productMapper.toResponse(product);
	}

	// Complete update by ID
	@Override
	@Transactional
	public ProductResponse updateProductById(Long id, ProductRequest productRequest) {

		Product existingProduct = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

		existingProduct.setName(productRequest.getName());
		existingProduct.setCategory(productRequest.getCategory());
		existingProduct.setQuantity(productRequest.getQuantity());
		existingProduct.setPrice(productRequest.getPrice());
		existingProduct.setStatus(productRequest.getStatus());

		Product updatedProduct = productRepository.save(existingProduct);

		return productMapper.toResponse(updatedProduct);
	}

	// Delete product by ID
	@Override
	@Transactional
	public void deleteProductById(Long id) {

		Product existingProduct = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

		productRepository.delete(existingProduct);
	}

	// Search product by name
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getProductByName(String name) {

		List<Product> products = productRepository.findByNameContainingIgnoreCase(name);

		return products.stream().map(productMapper::toResponse).toList();
	}

	// Filter products by category
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getProductByCategory(String category) {

		List<Product> products = productRepository.findByCategory(category);

		return products.stream().map(productMapper::toResponse).toList();
	}

	// Filter products by quantity
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getProductByQuantity(Long quantity) {

		List<Product> products = productRepository.findByQuantity(quantity);

		return products.stream().map(productMapper::toResponse).toList();
	}

	// Filter products by price
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getProductByPrice(BigDecimal price) {

		List<Product> products = productRepository.findByPrice(price);

		return products.stream().map(productMapper::toResponse).toList();
	}

	// Filter products by status
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getProductByStatus(String status) {

		List<Product> products = productRepository.findByStatus(status);

		return products.stream().map(productMapper::toResponse).toList();
	}

}

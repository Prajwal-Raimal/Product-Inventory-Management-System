
package com.ems.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.request.ProductRequest;
import com.ems.dto.response.PageResponse;
import com.ems.dto.response.ProductResponse;
import com.ems.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Product Inventory Management System", description = "APIs for managing product records")
public class ProductController {

	private final ProductService productService;

	// Pagination
	@GetMapping("/pagination")
	@Operation(summary = "Get products with pagination", description = "Returns products using page number and page size")
	public ResponseEntity<PageResponse<ProductResponse>> getAllProductsByPagination(
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {

		PageResponse<ProductResponse> products = productService.getAllProductsByPagination(page, size);

		return ResponseEntity.ok(products);
	}

	// Sorting
	@GetMapping("/sorting")
	@Operation(summary = "Get products with sorting", description = "Returns products sorted by the selected field and direction")
	public ResponseEntity<List<ProductResponse>> getAllProductsBySorting(
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String direction) {

		List<ProductResponse> products = productService.getAllProductsBySorting(sortBy, direction);

		return ResponseEntity.ok(products);
	}

	// Get all products
	@GetMapping
	@Operation(summary = "Get all products", description = "Returns a list of all products")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Products retrieved successfully") })
	public ResponseEntity<List<ProductResponse>> getAllProducts() {

		List<ProductResponse> products = productService.getAllProducts();

		return ResponseEntity.ok(products);
	}

	// Create product
	@PostMapping
	@Operation(summary = "Create a new product", description = "Creates a product and saves it in the database")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Product created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid product request") })
	public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest) {

		ProductResponse product = productService.createProduct(productRequest);

		return new ResponseEntity<>(product, HttpStatus.CREATED);
	}

	// Get product by ID
	@GetMapping("/{id}")
	@Operation(summary = "Get product by ID", description = "Returns product details using the product ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product found"),
			@ApiResponse(responseCode = "404", description = "Product not found") })
	public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {

		ProductResponse product = productService.getProductById(id);

		return ResponseEntity.ok(product);
	}

	// Complete update by ID
	@PutMapping("/{id}")
	@Operation(summary = "Update product", description = "Completely updates an existing product using its ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product updated successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid product request"),
			@ApiResponse(responseCode = "404", description = "Product not found") })
	public ResponseEntity<ProductResponse> updateProductById(@PathVariable Long id,
			@Valid @RequestBody ProductRequest productRequest) {

		ProductResponse product = productService.updateProductById(id, productRequest);

		return ResponseEntity.ok(product);
	}

	// Delete product by ID
	@DeleteMapping("/{id}")
	@Operation(summary = "Delete product", description = "Deletes an existing product using its ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Product not found") })
	public ResponseEntity<Void> deleteProductById(@PathVariable Long id) {

		productService.deleteProductById(id);

		return ResponseEntity.noContent().build();
	}

	// Filter products by category
	@GetMapping("/filter/category")
	@Operation(summary = "Filter products by category", description = "Returns products belonging to the specified category")
	public ResponseEntity<List<ProductResponse>> getProductByCategory(@RequestParam String category) {

		List<ProductResponse> products = productService.getProductByCategory(category);

		return ResponseEntity.ok(products);
	}

	// Search products by name
	@GetMapping("/filter/name")
	@Operation(summary = "Search products by name", description = "Returns products matching the specified product name")
	public ResponseEntity<List<ProductResponse>> getProductByName(@RequestParam String name) {

		List<ProductResponse> products = productService.getProductByName(name);

		return ResponseEntity.ok(products);
	}

	// Filter products by quantity
	@GetMapping("/filter/quantity")
	@Operation(summary = "Filter products by quantity", description = "Returns products matching the specified quantity")
	public ResponseEntity<List<ProductResponse>> getProductByQuantity(@RequestParam Long quantity) {

		List<ProductResponse> products = productService.getProductByQuantity(quantity);

		return ResponseEntity.ok(products);
	}

	// Filter products by price
	@GetMapping("/filter/price")
	@Operation(summary = "Filter products by price", description = "Returns products matching the specified price")
	public ResponseEntity<List<ProductResponse>> getProductByPrice(@RequestParam BigDecimal price) {

		List<ProductResponse> products = productService.getProductByPrice(price);

		return ResponseEntity.ok(products);
	}

	// Filter products by status
	@GetMapping("/filter/status")
	@Operation(summary = "Filter products by status", description = "Returns products matching the specified status")
	public ResponseEntity<List<ProductResponse>> getProductByStatus(@RequestParam String status) {

		List<ProductResponse> products = productService.getProductByStatus(status);

		return ResponseEntity.ok(products);
	}
}

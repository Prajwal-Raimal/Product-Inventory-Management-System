
package com.ems.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.ems.dto.request.ProductRequest;
import com.ems.dto.response.PageResponse;
import com.ems.dto.response.ProductResponse;
import com.ems.entity.Product;
import com.ems.execption.ResourceNotFoundException;
import com.ems.mapper.ProductMapper;
import com.ems.repository.ProductRepository;
import com.ems.service.impl.ProductServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

	@Mock
	private ProductRepository productRepository;

	@Mock
	private ProductMapper productMapper;

	@InjectMocks
	private ProductServiceImpl productService;

	private Product product;
	private ProductRequest productRequest;
	private ProductResponse productResponse;

	@BeforeEach
	void setUp() {

		productRequest = new ProductRequest();
		productRequest.setName("Dell Laptop");
		productRequest.setCategory("Electronics");
		productRequest.setQuantity(10L);
		productRequest.setPrice(new BigDecimal("55000.00"));
		productRequest.setStatus("ACTIVE");

		product = new Product();
		product.setId(1L);
		product.setName("Dell Laptop");
		product.setCategory("Electronics");
		product.setQuantity(10L);
		product.setPrice(new BigDecimal("55000.00"));
		product.setStatus("ACTIVE");

		productResponse = new ProductResponse();
		productResponse.setId(1L);
		productResponse.setName("Dell Laptop");
		productResponse.setCategory("Electronics");
		productResponse.setQuantity(10L);
		productResponse.setPrice(new BigDecimal("55000.00"));
		productResponse.setStatus("ACTIVE");
	}

	// 1. Create Product
	@Test
	void createProduct_shouldReturnCreatedProduct() {

		when(productMapper.toEntity(productRequest)).thenReturn(product);
		when(productRepository.save(product)).thenReturn(product);
		when(productMapper.toResponse(product)).thenReturn(productResponse);

		ProductResponse result = productService.createProduct(productRequest);

		assertEquals(1L, result.getId());
		assertEquals("Dell Laptop", result.getName());
		assertEquals(new BigDecimal("55000.00"), result.getPrice());

		verify(productRepository, times(1)).save(product);
	}

	// 2. Get All Products
	@Test
	void getAllProducts_shouldReturnProductList() {

		when(productRepository.findAll()).thenReturn(List.of(product));
		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getAllProducts();

		assertEquals(1, result.size());
		assertEquals("Dell Laptop", result.get(0).getName());

		verify(productRepository, times(1)).findAll();
	}

	// 3. Get Product By ID - Success
	@Test
	void getProductById_shouldReturnProduct() {

		when(productRepository.findById(1L)).thenReturn(Optional.of(product));
		when(productMapper.toResponse(product)).thenReturn(productResponse);

		ProductResponse result = productService.getProductById(1L);

		assertEquals(1L, result.getId());
		assertEquals("Dell Laptop", result.getName());

		verify(productRepository).findById(1L);
	}

	// 4. Get Product By ID - Not Found
	@Test
	void getProductById_shouldThrowExceptionWhenProductNotFound() {

		when(productRepository.findById(100L)).thenReturn(Optional.empty());

		assertThrows(ResourceNotFoundException.class, () -> productService.getProductById(100L));

		verify(productRepository).findById(100L);
	}

	// 5. Update Product
	@Test
	void updateProductById_shouldUpdateProduct() {

		productRequest.setName("HP Laptop");

		when(productRepository.findById(1L)).thenReturn(Optional.of(product));
		when(productRepository.save(any(Product.class))).thenReturn(product);
		when(productMapper.toResponse(product)).thenReturn(productResponse);

		ProductResponse result = productService.updateProductById(1L, productRequest);

		assertEquals("HP Laptop", product.getName());

		verify(productRepository).findById(1L);
		verify(productRepository).save(product);
	}

	// 6. Update Product - Not Found
	@Test
	void updateProductById_shouldThrowExceptionWhenProductNotFound() {

		when(productRepository.findById(100L)).thenReturn(Optional.empty());

		assertThrows(ResourceNotFoundException.class, () -> productService.updateProductById(100L, productRequest));

		verify(productRepository, never()).save(any(Product.class));
	}

	// 7. Delete Product
	@Test
	void deleteProductById_shouldDeleteProduct() {

		when(productRepository.findById(1L)).thenReturn(Optional.of(product));

		productService.deleteProductById(1L);

		verify(productRepository).findById(1L);
		verify(productRepository).delete(product);
	}

	// 8. Delete Product - Not Found
	@Test
	void deleteProductById_shouldThrowExceptionWhenProductNotFound() {

		when(productRepository.findById(100L)).thenReturn(Optional.empty());

		assertThrows(ResourceNotFoundException.class, () -> productService.deleteProductById(100L));

		verify(productRepository, never()).delete(any(Product.class));
	}

	// 9. Search Product By Name
	@Test
	void getProductByName_shouldReturnMatchingProducts() {

		when(productRepository.findByNameContainingIgnoreCase("Dell")).thenReturn(List.of(product));

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getProductByName("Dell");

		assertEquals(1, result.size());
		assertEquals("Dell Laptop", result.get(0).getName());
	}

	// 10. Filter Product By Category
	@Test
	void getProductByCategory_shouldReturnMatchingProducts() {

		when(productRepository.findByCategory("Electronics")).thenReturn(List.of(product));

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getProductByCategory("Electronics");

		assertEquals(1, result.size());
		assertEquals("Electronics", result.get(0).getCategory());
	}

	// 11. Filter Product By Quantity
	@Test
	void getProductByQuantity_shouldReturnMatchingProducts() {

		when(productRepository.findByQuantity(10L)).thenReturn(List.of(product));

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getProductByQuantity(10L);

		assertEquals(1, result.size());
		assertEquals(10L, result.get(0).getQuantity());
	}

	// 12. Filter Product By Price
	@Test
	void getProductByPrice_shouldReturnMatchingProducts() {

		BigDecimal price = new BigDecimal("55000.00");

		when(productRepository.findByPrice(price)).thenReturn(List.of(product));

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getProductByPrice(price);

		assertEquals(1, result.size());
		assertEquals(price, result.get(0).getPrice());
	}

	// 13. Filter Product By Status
	@Test
	void getProductByStatus_shouldReturnMatchingProducts() {

		when(productRepository.findByStatus("ACTIVE")).thenReturn(List.of(product));

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getProductByStatus("ACTIVE");

		assertEquals(1, result.size());
		assertEquals("ACTIVE", result.get(0).getStatus());
	}

	// 14. Sorting - Ascending
	@Test
	void getAllProductsBySorting_shouldReturnSortedProducts() {

		when(productRepository.findAll(any(Sort.class))).thenReturn(List.of(product));

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getAllProductsBySorting("price", "asc");

		assertEquals(1, result.size());
		verify(productRepository).findAll(any(Sort.class));
	}

	// 15. Sorting - Descending
	@Test
	void getAllProductsBySorting_shouldSupportDescendingOrder() {

		when(productRepository.findAll(any(Sort.class))).thenReturn(List.of(product));

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		List<ProductResponse> result = productService.getAllProductsBySorting("price", "desc");

		assertEquals(1, result.size());
	}

	// 16. Sorting - Invalid Field
	@Test
	void getAllProductsBySorting_shouldThrowExceptionForInvalidField() {

		assertThrows(IllegalArgumentException.class,
				() -> productService.getAllProductsBySorting("invalidField", "asc"));

		verify(productRepository, never()).findAll(any(Sort.class));
	}

	// 17. Sorting - Invalid Direction
	@Test
	void getAllProductsBySorting_shouldThrowExceptionForInvalidDirection() {

		assertThrows(IllegalArgumentException.class, () -> productService.getAllProductsBySorting("price", "wrong"));

		verify(productRepository, never()).findAll(any(Sort.class));
	}

	// 18. Pagination
	@Test
	void getAllProductsByPagination_shouldReturnPaginatedProducts() {

		Page<Product> productPage = new PageImpl<>(List.of(product), Pageable.ofSize(10), 1);

		when(productRepository.findAll(any(Pageable.class))).thenReturn(productPage);

		when(productMapper.toResponse(product)).thenReturn(productResponse);

		PageResponse<ProductResponse> result = productService.getAllProductsByPagination(0, 10);

		assertEquals(1, result.getContent().size());
		assertEquals(0, result.getPageNumber());
		assertEquals(10, result.getPageSize());
		assertEquals(true, result.isFirst());
		assertEquals(true, result.isLast());

		verify(productRepository).findAll(any(Pageable.class));
	}
}

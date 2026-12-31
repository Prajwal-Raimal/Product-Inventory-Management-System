
package com.pims.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import com.pims.entity.Product;

@DataJpaTest
@ActiveProfiles("test")
class ProductRepositoryTest {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private TestEntityManager entityManager;

	private Product product;

	@BeforeEach
	void setUp() {

		product = new Product();
		product.setName("Dell Laptop");
		product.setCategory("Electronics");
		product.setQuantity(10L);
		product.setPrice(new BigDecimal("55000.00"));
		product.setStatus("ACTIVE");

		entityManager.persistAndFlush(product);
	}

	// 1. Save Product
	@Test
	void save_shouldStoreProductInDatabase() {

		Product newProduct = new Product();
		newProduct.setName("HP Laptop");
		newProduct.setCategory("Electronics");
		newProduct.setQuantity(5L);
		newProduct.setPrice(new BigDecimal("45000.00"));
		newProduct.setStatus("ACTIVE");

		Product savedProduct = productRepository.save(newProduct);

		assertTrue(savedProduct.getId() > 0);
		assertEquals("HP Laptop", savedProduct.getName());
	}

	// 2. Find Product By ID
	@Test
	void findById_shouldReturnProduct() {

		Optional<Product> result = productRepository.findById(product.getId());

		assertTrue(result.isPresent());
		assertEquals("Dell Laptop", result.get().getName());
	}

	// 3. Find All Products
	@Test
	void findAll_shouldReturnProductList() {

		List<Product> result = productRepository.findAll();

		assertFalse(result.isEmpty());
		assertEquals(1, result.size());
	}

	// 4. Search Product By Name
	@Test
	void findByNameContainingIgnoreCase_shouldReturnMatchingProducts() {

		List<Product> result = productRepository.findByNameContainingIgnoreCase("dell");

		assertEquals(1, result.size());
		assertEquals("Dell Laptop", result.get(0).getName());
	}

	// 5. Find Product By Category
	@Test
	void findByCategory_shouldReturnMatchingProducts() {

		List<Product> result = productRepository.findByCategory("Electronics");

		assertEquals(1, result.size());
		assertEquals("Electronics", result.get(0).getCategory());
	}

	// 6. Find Product By Quantity
	@Test
	void findByQuantity_shouldReturnMatchingProducts() {

		List<Product> result = productRepository.findByQuantity(10L);

		assertEquals(1, result.size());
		assertEquals(10L, result.get(0).getQuantity());
	}

	// 7. Find Product By Price
	@Test
	void findByPrice_shouldReturnMatchingProducts() {

		List<Product> result = productRepository.findByPrice(new BigDecimal("55000.00"));

		assertEquals(1, result.size());
		assertEquals(new BigDecimal("55000.00"), result.get(0).getPrice());
	}

	// 8. Find Product By Status
	@Test
	void findByStatus_shouldReturnMatchingProducts() {

		List<Product> result = productRepository.findByStatus("ACTIVE");

		assertEquals(1, result.size());
		assertEquals("ACTIVE", result.get(0).getStatus());
	}

	// 9. Delete Product By ID
	@Test
	void deleteById_shouldRemoveProductFromDatabase() {

		Long productId = product.getId();

		productRepository.deleteById(productId);
		productRepository.flush();

		Optional<Product> result = productRepository.findById(productId);

		assertFalse(result.isPresent());
	}
}

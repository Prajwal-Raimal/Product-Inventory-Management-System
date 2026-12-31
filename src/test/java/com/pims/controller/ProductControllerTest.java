
package com.pims.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.pims.dto.request.ProductRequest;
import com.pims.dto.response.PageResponse;
import com.pims.dto.response.ProductResponse;
import com.pims.service.ProductService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@MockitoBean
	private ProductService productService;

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

		productResponse = new ProductResponse();
		productResponse.setId(1L);
		productResponse.setName("Dell Laptop");
		productResponse.setCategory("Electronics");
		productResponse.setQuantity(10L);
		productResponse.setPrice(new BigDecimal("55000.00"));
		productResponse.setStatus("ACTIVE");
		productResponse.setCreatedAt(LocalDateTime.now());
		productResponse.setUpdatedAt(LocalDateTime.now());
	}

	// 1. Get All Products
	@Test
	void getAllProducts_shouldReturnProductList() throws Exception {

		when(productService.getAllProducts()).thenReturn(List.of(productResponse));

		mockMvc.perform(get("/api/products")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(1))
				.andExpect(jsonPath("$[0].name").value("Dell Laptop"))
				.andExpect(jsonPath("$[0].category").value("Electronics"));

		verify(productService).getAllProducts();
	}

	// 2. Create Product
	@Test
	void createProduct_shouldReturnCreatedProduct() throws Exception {

		when(productService.createProduct(any(ProductRequest.class))).thenReturn(productResponse);

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(productRequest))).andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.name").value("Dell Laptop"));

		verify(productService).createProduct(any(ProductRequest.class));
	}

	// 3. Get Product By ID
	@Test
	void getProductById_shouldReturnProduct() throws Exception {

		when(productService.getProductById(1L)).thenReturn(productResponse);

		mockMvc.perform(get("/api/products/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.name").value("Dell Laptop"));

		verify(productService).getProductById(1L);
	}

	// 4. Update Product
	@Test
	void updateProductById_shouldReturnUpdatedProduct() throws Exception {

		when(productService.updateProductById(eq(1L), any(ProductRequest.class))).thenReturn(productResponse);

		mockMvc.perform(put("/api/products/1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(productRequest))).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.name").value("Dell Laptop"));

		verify(productService).updateProductById(eq(1L), any(ProductRequest.class));
	}

	// 5. Delete Product
	@Test
	void deleteProductById_shouldReturnNoContent() throws Exception {

		mockMvc.perform(delete("/api/products/1")).andExpect(status().isNoContent());

		verify(productService).deleteProductById(1L);
	}

	// 6. Get Products With Pagination
	@Test
	void getAllProductsByPagination_shouldReturnPageResponse() throws Exception {

		PageResponse<ProductResponse> pageResponse = new PageResponse<>();

		when(productService.getAllProductsByPagination(0, 10)).thenReturn(pageResponse);

		mockMvc.perform(get("/api/products/pagination").param("page", "0").param("size", "10"))
				.andExpect(status().isOk());

		verify(productService).getAllProductsByPagination(0, 10);
	}

	// 7. Get Products With Sorting
	@Test
	void getAllProductsBySorting_shouldReturnSortedProducts() throws Exception {

		when(productService.getAllProductsBySorting("price", "asc")).thenReturn(List.of(productResponse));

		mockMvc.perform(get("/api/products/sorting").param("sortBy", "price").param("direction", "asc"))
				.andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("Dell Laptop"));

		verify(productService).getAllProductsBySorting("price", "asc");
	}

	// 8. Filter Products By Name
	@Test
	void getProductByName_shouldReturnMatchingProducts() throws Exception {

		when(productService.getProductByName("Dell")).thenReturn(List.of(productResponse));

		mockMvc.perform(get("/api/products/filter/name").param("name", "Dell")).andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("Dell Laptop"));

		verify(productService).getProductByName("Dell");
	}

	// 9. Filter Products By Category
	@Test
	void getProductByCategory_shouldReturnMatchingProducts() throws Exception {

		when(productService.getProductByCategory("Electronics")).thenReturn(List.of(productResponse));

		mockMvc.perform(get("/api/products/filter/category").param("category", "Electronics"))
				.andExpect(status().isOk()).andExpect(jsonPath("$[0].category").value("Electronics"));

		verify(productService).getProductByCategory("Electronics");
	}

	// 10. Filter Products By Quantity
	@Test
	void getProductByQuantity_shouldReturnMatchingProducts() throws Exception {

		when(productService.getProductByQuantity(10L)).thenReturn(List.of(productResponse));

		mockMvc.perform(get("/api/products/filter/quantity").param("quantity", "10")).andExpect(status().isOk())
				.andExpect(jsonPath("$[0].quantity").value(10));

		verify(productService).getProductByQuantity(10L);
	}

	// 11. Filter Products By Price
	@Test
	void getProductByPrice_shouldReturnMatchingProducts() throws Exception {

		BigDecimal price = new BigDecimal("55000.00");

		when(productService.getProductByPrice(price)).thenReturn(List.of(productResponse));

		mockMvc.perform(get("/api/products/filter/price").param("price", "55000.00")).andExpect(status().isOk())
				.andExpect(jsonPath("$[0].price").value(55000.00));

		verify(productService).getProductByPrice(price);
	}

	// 12. Filter Products By Status
	@Test
	void getProductByStatus_shouldReturnMatchingProducts() throws Exception {

		when(productService.getProductByStatus("ACTIVE")).thenReturn(List.of(productResponse));

		mockMvc.perform(get("/api/products/filter/status").param("status", "ACTIVE")).andExpect(status().isOk())
				.andExpect(jsonPath("$[0].status").value("ACTIVE"));

		verify(productService).getProductByStatus("ACTIVE");
	}

	// 13. Create Product With Invalid Request
	@Test
	void createProduct_withInvalidRequest_shouldReturnBadRequest() throws Exception {

		productRequest.setName("");

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(productRequest))).andExpect(status().isBadRequest());
	}
}

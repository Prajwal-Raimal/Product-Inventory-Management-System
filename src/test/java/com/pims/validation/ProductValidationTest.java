
package com.pims.validation;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.pims.controller.ProductController;
import com.pims.execption.GlobalExceptionHandler;
import com.pims.service.ProductService;

@WebMvcTest(ProductController.class)
@Import(GlobalExceptionHandler.class)
class ProductValidationTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ProductService productService;

	// 1. Validate Empty Product Name
	@Test
	void createProduct_withEmptyName_shouldReturnBadRequest() throws Exception {

		String request = """
				{
				    "name": "",
				    "category": "Electronics",
				    "quantity": 10,
				    "price": 55000.00,
				    "status": "ACTIVE"
				}
				""";

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.name").value("Product name is required"));

		verifyNoInteractions(productService);
	}

	// 2. Validate Empty Category
	@Test
	void createProduct_withEmptyCategory_shouldReturnBadRequest() throws Exception {

		String request = """
				{
				    "name": "Dell Laptop",
				    "category": "",
				    "quantity": 10,
				    "price": 55000.00,
				    "status": "ACTIVE"
				}
				""";

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.category").value("Category is required"));

		verifyNoInteractions(productService);
	}

	// 3. Validate Negative Quantity
	@Test
	void createProduct_withNegativeQuantity_shouldReturnBadRequest() throws Exception {

		String request = """
				{
				    "name": "Dell Laptop",
				    "category": "Electronics",
				    "quantity": -5,
				    "price": 55000.00,
				    "status": "ACTIVE"
				}
				""";

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.quantity").value("Quantity cannot be negative"));

		verifyNoInteractions(productService);
	}

	// 4. Validate Zero Price
	@Test
	void createProduct_withZeroPrice_shouldReturnBadRequest() throws Exception {

		String request = """
				{
				    "name": "Dell Laptop",
				    "category": "Electronics",
				    "quantity": 10,
				    "price": 0,
				    "status": "ACTIVE"
				}
				""";

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.price").value("Price must be greater than zero"));

		verifyNoInteractions(productService);
	}

	// 5. Validate Missing Quantity
	@Test
	void createProduct_withMissingQuantity_shouldReturnBadRequest() throws Exception {

		String request = """
				{
				    "name": "Dell Laptop",
				    "category": "Electronics",
				    "price": 55000.00,
				    "status": "ACTIVE"
				}
				""";

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.quantity").value("Quantity is required"));

		verifyNoInteractions(productService);
	}

	// 6. Validate Product Name Length
	@Test
	void createProduct_withLongName_shouldReturnBadRequest() throws Exception {

		String request = """
				{
				    "name": "This product name is definitely longer than fifty characters",
				    "category": "Electronics",
				    "quantity": 10,
				    "price": 55000.00,
				    "status": "ACTIVE"
				}
				""";

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.name").value("Product name must not exceed 50 characters"));

		verifyNoInteractions(productService);
	}

	// 7. Validate Empty Status
	@Test
	void createProduct_withEmptyStatus_shouldReturnBadRequest() throws Exception {

		String request = """
				{
				    "name": "Dell Laptop",
				    "category": "Electronics",
				    "quantity": 10,
				    "price": 55000.00,
				    "status": ""
				}
				""";

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value("Product status is required"));

		verifyNoInteractions(productService);
	}
}


package com.pims.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.pims.repository.ProductRepository;
import com.jayway.jsonpath.JsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ProductIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ProductRepository productRepository;

	@BeforeEach
	void setUp() {
		productRepository.deleteAll();
	}

	@Test
	void productCrudFlow_shouldWorkSuccessfully() throws Exception {

		// 1. Create Product
		String requestBody = """
				{
				    "name": "Dell Laptop",
				    "category": "Electronics",
				    "quantity": 10,
				    "price": 55000.00,
				    "status": "ACTIVE"
				}
				""";

		MvcResult createResult = mockMvc
				.perform(post("/api/products/").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Dell Laptop"))
				.andExpect(jsonPath("$.category").value("Electronics")).andReturn();

		// Get generated product ID
		Number productId = JsonPath.read(createResult.getResponse().getContentAsString(), "$.id");

		// 2. Get Product By ID
		mockMvc.perform(get("/api/products/{id}", productId.longValue())).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(productId.intValue()))
				.andExpect(jsonPath("$.name").value("Dell Laptop"));

		// 3. Update Product
		String updateRequest = """
				{
				    "name": "HP Laptop",
				    "category": "Electronics",
				    "quantity": 15,
				    "price": 45000.00,
				    "status": "ACTIVE"
				}
				""";

		mockMvc.perform(put("/api/products/{id}", productId.longValue()).contentType(MediaType.APPLICATION_JSON)
				.content(updateRequest)).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("HP Laptop"))
				.andExpect(jsonPath("$.quantity").value(15));

		// 4. Delete Product
		mockMvc.perform(delete("/api/products/{id}", productId.longValue())).andExpect(status().isNoContent());

		// 5. Verify Product Is Deleted
		mockMvc.perform(get("/api/products/{id}", productId.longValue())).andExpect(status().isNotFound());
	}
}

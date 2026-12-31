
package com.pims.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.pims.dto.request.ProductRequest;
import com.pims.dto.response.ProductResponse;
import com.pims.entity.Product;

class ProductMapperTest {

    private ProductMapper productMapper;

    private ProductRequest productRequest;
    private Product product;

    @BeforeEach
    void setUp() {

        productMapper = new ProductMapper();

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
    }

    // 1. Test Request DTO to Entity
    @Test
    void toEntity_shouldMapProductRequestToProduct() {

        Product result = productMapper.toEntity(productRequest);

        assertNotNull(result);

        assertEquals("Dell Laptop", result.getName());
        assertEquals("Electronics", result.getCategory());
        assertEquals(10L, result.getQuantity());
        assertEquals(new BigDecimal("55000.00"), result.getPrice());
        assertEquals("ACTIVE", result.getStatus());
    }

    // 2. Test Entity to Response DTO
    @Test
    void toResponse_shouldMapProductToProductResponse() {

        ProductResponse result = productMapper.toResponse(product);

        assertNotNull(result);

        assertEquals(1L, result.getId());
        assertEquals("Dell Laptop", result.getName());
        assertEquals("Electronics", result.getCategory());
        assertEquals(10L, result.getQuantity());
        assertEquals(new BigDecimal("55000.00"), result.getPrice());
        assertEquals("ACTIVE", result.getStatus());
    }
}

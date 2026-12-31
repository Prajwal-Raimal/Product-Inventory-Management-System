package com.pims.dto.request;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Product Creation request")
public class ProductRequest {

	@NotBlank(message = "Product name is required")
	@Size(max = 50, message = "Product name must not exceed 50 characters")
	private String name;

	@NotBlank(message = "Category is required")
	@Size(max = 50, message = "Category must not exceed 50 characters")
	private String category;

	@NotNull(message = "Quantity is required")
	@PositiveOrZero(message = "Quantity cannot be negative")
	private Long quantity;

	@NotNull(message = "Price is required")
	@Positive(message = "Price must be greater than zero")
	private BigDecimal price;

	@NotBlank(message = "Product status is required")
	@Size(max = 20, message = "Status must not exceed 20 characters")
	private String status;

}

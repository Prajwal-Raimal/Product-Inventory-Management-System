package com.pims.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {

	private Long id;

	private String name;

	private String category;

	private Long quantity;

	private BigDecimal price;

	private String status;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

}

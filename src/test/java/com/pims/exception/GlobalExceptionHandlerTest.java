
package com.pims.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.mock.web.MockHttpServletRequest;

import com.pims.execption.BadRequestException;
import com.pims.execption.DuplicateResponseException;
import com.pims.execption.ErrorResponse;
import com.pims.execption.GlobalExceptionHandler;
import com.pims.execption.ResourceNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

class GlobalExceptionHandlerTest {

	private GlobalExceptionHandler exceptionHandler;
	private HttpServletRequest request;

	@BeforeEach
	void setUp() {
		exceptionHandler = new GlobalExceptionHandler();

		MockHttpServletRequest mockRequest = new MockHttpServletRequest();
		mockRequest.setRequestURI("/api/products");

		request = mockRequest;
	}

	@Test
	void handleResourceNotFoundException_shouldReturn404() {

		ResourceNotFoundException exception = new ResourceNotFoundException("Product not found");

		ResponseEntity<ErrorResponse> response = exceptionHandler.handleResourceNotFoundException(exception, request);

		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
		assertNotNull(response.getBody());
	}

	@Test
	void handleDuplicateResponseException_shouldReturn409() {

		DuplicateResponseException exception = new DuplicateResponseException("Product already exists");

		ResponseEntity<ErrorResponse> response = exceptionHandler.handleDuplicateResponseException(exception, request);

		assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
		assertNotNull(response.getBody());
	}

	@Test
	void handleBadRequestException_shouldReturn400() {

		BadRequestException exception = new BadRequestException("Invalid product request");

		ResponseEntity<ErrorResponse> response = exceptionHandler.handleBadRequestException(exception, request);

		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
		assertNotNull(response.getBody());
	}

	@Test
	void handleInvalidJsonException_shouldReturn400() {

		HttpMessageNotReadableException exception = new HttpMessageNotReadableException("Invalid JSON", null);

		ResponseEntity<ErrorResponse> response = exceptionHandler.handleInvalidJsonException(exception, request);

		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
		assertNotNull(response.getBody());
	}

	@Test
	void handleGlobalException_shouldReturn500() {

		Exception exception = new Exception("Unexpected error");

		ResponseEntity<ErrorResponse> response = exceptionHandler.handleGlobalException(exception, request);

		assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
		assertNotNull(response.getBody());
	}
}

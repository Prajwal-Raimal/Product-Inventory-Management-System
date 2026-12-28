package com.ems.config.copy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI ProductOpenAPI() {
		return new OpenAPI().info(new Info().title("Product inventory Management System").version("1.0.0")
				.description("REST APIs for Manageming Proudcts records")
				.contact(new Contact().name("Backend Development Team").email("backend@example.com"))
				.license(new License().name("Internal Use")));
	}
}

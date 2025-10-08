package com.product_service_app.dto;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Productdto {

	private Long Id;
	
	@Column(nullable = false)
	@NotBlank(message = "Product name is mandatory")
	@Size(min = 2, max = 50, message = "Product name should be between 2 to 50 characters")
	private String name;

	@Column(length = 200)
	@Size(max = 200, message = "description should less than 200 characters")
	private String description;

	@NotNull(message = "price is mandatory")
	@Positive(message = "price must be positive")
	private double price;

	@NotNull(message = "Quantity is mandatory")
	@Min(value = 0, message = "Quantity must be non-negative")
	private int quantity;

	private Date createdAt;

}

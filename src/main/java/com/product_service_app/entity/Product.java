package com.product_service_app.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "products")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long id;

	@Column(nullable = false)
	@NotBlank(message = "Product name is mandatory")
	@Size(min = 2, max = 50, message = "Product name should be between 2 to 50 characters")
	private String name;

	@Column(length = 200)
	@Size(max = 200, message = "description should less than 200 characters")
	private String description;

	// @NotBlank is meant for String fields only —Using it on double or int will
	// cause validation errors.
	// Use @NotNull, @Positive, or @Min instead.

	@NotNull(message = "price is mandatory")
	@Positive(message = "price must be positive")
	private double price;

	@NotNull(message = "Quantity is mandatory")
	@Min(value = 0, message = "Quantity must be non-negative")
	private int quantity;

	@Temporal(TemporalType.TIMESTAMP) // store both date and time.
	@Column(updatable = false) // Marks this column as non-updatable after the row is created.
								// Once createdAt is set, JPA won’t update it during entity updates
	private Date createdAt;

	// Automatically set createdAt before saving
	
	@PrePersist // @PrePersist is executed before the entity is saved to the database for the
				// first time.
	protected void onCreate() { // onCreate() sets createdAt to the current date and time automatically when the
								// entity is created.
		createdAt = new Date();
	}

}

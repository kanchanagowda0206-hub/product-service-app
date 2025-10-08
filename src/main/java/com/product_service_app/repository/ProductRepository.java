package com.product_service_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product_service_app.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}

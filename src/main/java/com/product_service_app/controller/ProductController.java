package com.product_service_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product_service_app.dto.Productdto;
import com.product_service_app.entity.Product;
import com.product_service_app.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	ProductService productService;

	@PostMapping("/create")
	public Product createProduct(@RequestBody Productdto productdto) {
		return productService.createProduct(productdto);
	}
	
	@GetMapping("/all")
	public List<Product> getAllProducts() {
		return productService.getAllProducts();
	}
	
	//Read (Pagination + Sorting)
	@GetMapping("/all")
	public Page<Product> getAllProducts(
		@RequestParam(defaultValue = "0") int page,
		@RequestParam(defaultValue = "5") int size,
		@RequestParam(defaultValue = "id") String sortBy) {
		return productService.getAllProducts(page, size, sortBy);
	}
	
	@GetMapping("/{id}")
	public Product getProductById(@PathVariable Long Id) {
	return	productService.getProductById(Id);
	}
	
	@PutMapping("/{id}")
	public Product updateProduct(@PathVariable Long Id, @RequestBody Productdto productdto) {
		return productService.updateProduct(Id, productdto);
	}
	
	@DeleteMapping("/{id}")
	public void deleteByProductId(@PathVariable Long Id) {
		productService.deleteProduct(Id);
	}
}

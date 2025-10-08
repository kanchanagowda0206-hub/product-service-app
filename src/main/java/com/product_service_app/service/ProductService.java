package com.product_service_app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.product_service_app.dto.Productdto;
import com.product_service_app.entity.Product;
import com.product_service_app.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;

	//create
	public Product createProduct(Productdto productdto) {
		Product product = new Product();
		product.setId(productdto.getId());
		product.setName(productdto.getName());
		product.setDescription(productdto.getDescription());
		product.setPrice(productdto.getPrice());
		product.setQuantity(productdto.getQuantity());
		product.setCreatedAt(productdto.getCreatedAt());
		Product p = productRepository.save(product);
		return p;
	}
	
	// Read with pagination + sorting
public Page<Product> getAllProducts(int page, int size,String sortBy) {
	Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
	return productRepository.findAll(pageable);
}
	
	//getAll
	public List<Product> getAllProducts() {
		List<Product> products = productRepository.findAll();
		return products;
	}

	//Read By Id
	public Product getProductById(Long Id) {
		return productRepository.findById(Id).orElse(null);
	}

	//update By Id
	public Product updateProduct(Long Id, Productdto productdto) {
		Product existing = productRepository.findById(Id).orElse(null);
		if (existing != null) {
			existing.setName(productdto.getName());
			existing.setDescription(productdto.getDescription());
			existing.setPrice(productdto.getPrice());
			existing.setQuantity(productdto.getQuantity());
			existing.setCreatedAt(productdto.getCreatedAt());
			return productRepository.save(existing);
		}
		return null;
	}

	//Delete By Id
	public void deleteProduct(Long Id) {
		productRepository.deleteById(Id);
	}
}

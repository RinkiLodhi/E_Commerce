package com.example.e_commerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.e_commerce.dto.ProductRequestDTO;
import com.example.e_commerce.dto.ProductResponseDTO;
import com.example.e_commerce.service.ProductService;


@RestController
@RequestMapping("/api/v1")
public class ProductController {
	
 @Autowired
 private ProductService productService;

 @PostMapping("/products")
	    public ResponseEntity<ProductResponseDTO> add(@RequestBody ProductRequestDTO dto) {
	        return ResponseEntity.ok(productService.addProduct(dto));
	    }
@GetMapping("/products")
	    public ResponseEntity<List<ProductResponseDTO>> getAll() {
	        return ResponseEntity.ok(productService.getAllProducts());
	    }
 @GetMapping("/products/{id}")
	    public ResponseEntity<ProductResponseDTO> getById(@PathVariable Long id) {
	        return ResponseEntity.ok(productService.getProductById(id));
	    }
 @PutMapping("/products/{id}")
	    public ResponseEntity<ProductResponseDTO> update(@PathVariable Long id, @RequestBody ProductRequestDTO dto) {
	        return ResponseEntity.ok(productService.updateProduct(id, dto));
	    }
 @DeleteMapping("products/{id}")
	    public ResponseEntity<String> delete(@PathVariable Long id) {
	        return ResponseEntity.ok(productService.deleteProduct(id));
	    }
	
	
	
	
}
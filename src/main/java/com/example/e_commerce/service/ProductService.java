package com.example.e_commerce.service;

import java.util.List;

import com.example.e_commerce.dto.ProductRequestDTO;
import com.example.e_commerce.dto.ProductResponseDTO;

public interface ProductService {
	
    ProductResponseDTO addProduct(ProductRequestDTO dto);     // CREATE
    List<ProductResponseDTO> getAllProducts();                // READ (all)
    ProductResponseDTO getProductById(Long id);               // READ (one)
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto); // UPDATE
    String deleteProduct(Long id);                            // DELETE
}


	
	
  

	
	




package com.example.e_commerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.e_commerce.dto.ProductRequestDTO;
import com.example.e_commerce.dto.ProductResponseDTO;
import com.example.e_commerce.modal.Category;
import com.example.e_commerce.modal.Product;
import com.example.e_commerce.repository.CategoryRepository;
import com.example.e_commerce.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
	
@Autowired
	    private ProductRepository productRepository;
 @Autowired
	    private CategoryRepository categoryRepository;

	@Override
	public ProductResponseDTO addProduct(ProductRequestDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Invalid category ID"));

        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setDiscount(dto.getDiscount());
        product.setSellingPrice(dto.getSellingPrice());
        product.setStock(dto.getStock());
        product.setBrand(dto.getBrand());
        product.setCategory(category);
        
        Product saved = productRepository.save(product);
        return convertToResponseDTO(saved);

	}
	
	private ProductResponseDTO convertToResponseDTO(Product product) {
	    ProductResponseDTO dto = new ProductResponseDTO();
	    dto.setProductId(product.getProductId());
	    dto.setProductName(product.getProductName());
	    dto.setDescription(product.getDescription());
	    dto.setPrice(product.getPrice());
	    dto.setDiscount(product.getDiscount());
	    dto.setSellingPrice(product.getSellingPrice());
	    dto.setStock(product.getStock());
	    dto.setBrand(product.getBrand());
	    dto.setCategoryName(product.getCategory().getCategoryName());
	    return dto;
	}
	



	@Override
	public List<ProductResponseDTO> getAllProducts() {
		return productRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .toList();
	}

	@Override
	public ProductResponseDTO getProductById(Long id) {
		 Product product = productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found"));
	        return convertToResponseDTO(product);
	}

	@Override
	public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
		 Product product = productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        Category category = categoryRepository.findById(dto.getCategoryId())
	                .orElseThrow(() -> new RuntimeException("Invalid category ID"));

	        product.setProductName(dto.getProductName());
	        product.setDescription(dto.getDescription());
	        product.setPrice(dto.getPrice());
	        product.setDiscount(dto.getDiscount());
	        product.setSellingPrice(dto.getSellingPrice());
	        product.setStock(dto.getStock());
	        product.setBrand(dto.getBrand());
	        product.setCategory(category);
	        Product updated = productRepository.save(product);
	        return convertToResponseDTO(updated);
	    }
	

	@Override
	public String deleteProduct(Long id) {
		  if (!productRepository.existsById(id)) {
	            throw new RuntimeException("Product not found");
	        }
	        productRepository.deleteById(id);
	        return "Product deleted successfully";
	}

}

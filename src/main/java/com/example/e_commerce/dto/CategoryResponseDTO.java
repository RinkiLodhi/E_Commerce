package com.example.e_commerce.dto;
import java.time.Instant;
import java.util.List;

public class CategoryResponseDTO {
	
	private Long id;
	private String categoryName;
	private Instant createdAt = Instant.now(); // automatic timestamp
	private String author;
	private List<ProductResponseDTO> products;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public List<ProductResponseDTO> getProducts() {
		return products;
	}
	public void setProducts(List<ProductResponseDTO> products) {
		this.products = products;
	} 
	
	
}
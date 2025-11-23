package com.example.e_commerce.service;
import java.util.List;

import com.example.e_commerce.dto.CategoryRequestDTO;
import com.example.e_commerce.dto.CategoryResponseDTO;

public interface CategoryService {
	
	  CategoryResponseDTO addCategory(CategoryRequestDTO dto);   // CREATE
	  
	   List<CategoryResponseDTO> getAllCategories();              // READ (all)
	   
	   CategoryResponseDTO getCategoryById(Long id);              // READ (one)
	   
	   CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto); // UPDATE
	   
	   String deleteCategory(Long id);                            // DELETE
	   
	}	
	



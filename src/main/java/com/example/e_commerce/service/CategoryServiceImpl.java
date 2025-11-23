package com.example.e_commerce.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.e_commerce.dto.CategoryRequestDTO;
import com.example.e_commerce.dto.CategoryResponseDTO;
import com.example.e_commerce.modal.Category;
import com.example.e_commerce.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public CategoryResponseDTO addCategory(CategoryRequestDTO dto) {
		 Category category = new Category();
	        category.setCategoryName(dto.getCategoryName());
	        Category saved = categoryRepository.save(category);

	        CategoryResponseDTO response = new CategoryResponseDTO();
	        response.setId(saved.getCategoryId());
	        response.setCategoryName(saved.getCategoryName());
	        return response;
	    }
	

	@Override
	public List<CategoryResponseDTO> getAllCategories() {
		 return categoryRepository.findAll().stream().map(cat -> {
	            CategoryResponseDTO res = new CategoryResponseDTO();
	            res.setId(cat.getCategoryId());
	            res.setCategoryName(cat.getCategoryName());
	            return res;
	        }).toList();
	}

	@Override
	public CategoryResponseDTO getCategoryById(Long id) {
		 Category category = categoryRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
	        CategoryResponseDTO res = new CategoryResponseDTO();
	        res.setId(category.getCategoryId());
	        res.setCategoryName(category.getCategoryName());
	        return res;
	}

	@Override
	public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto) {
		  Category category = categoryRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
		   category.setCategoryName(dto.getCategoryName());
	        Category updated = categoryRepository.save(category);

	        CategoryResponseDTO res = new CategoryResponseDTO();
	        res.setId(updated.getCategoryId());
	        res.setCategoryName(updated.getCategoryName());
	        return res;
	}

	@Override
	public String deleteCategory(Long id) {
		   if (!categoryRepository.existsById(id)) {
	            throw new RuntimeException("Category not found with id: " + id);
	        }
	        categoryRepository.deleteById(id);
	        return "Category Deleted Successfully!";
	}
	
	
	
	
	
}
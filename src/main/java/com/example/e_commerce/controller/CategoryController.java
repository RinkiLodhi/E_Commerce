package com.example.e_commerce.controller;

import java.util.ArrayList;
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

import com.example.e_commerce.dto.CategoryRequestDTO;
import com.example.e_commerce.dto.CategoryResponseDTO;
import com.example.e_commerce.modal.Category;
import com.example.e_commerce.service.CategoryService;


@RestController
@RequestMapping("api/v1")
public class CategoryController {
	
    @Autowired
    private CategoryService categoryService; 
    
    // CREATE CATEGORY
 @PostMapping("/categories")
  public ResponseEntity<String> createCategory(@RequestBody CategoryRequestDTO categoryRequestDTO) {
     categoryService.addCategory(categoryRequestDTO);
       return ResponseEntity.ok("Category Created Successfully");
    } 
 
 // GET ALL CATEGORIES
 @GetMapping("/categories")
 public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
     List<CategoryResponseDTO> list = categoryService.getAllCategories();
     return ResponseEntity.ok(list);
   }
 
 // GET CATEGORY BY ID
 @GetMapping("/categories/{id}")
 public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable Long id) {
     CategoryResponseDTO response = categoryService.getCategoryById(id);
     return ResponseEntity.ok(response);
 }
 
 // UPDATE CATEGORY
 @PutMapping("/categories/{id}")
 public ResponseEntity<String> updateCategory(
         @PathVariable Long id,
         @RequestBody CategoryRequestDTO categoryRequestDTO) {
     categoryService.updateCategory(id, categoryRequestDTO);
     return ResponseEntity.ok("Category Updated Successfully");
 }
 

 // DELETE CATEGORY
 @DeleteMapping("/categories/{id}")
 public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
     categoryService.deleteCategory(id);
     return ResponseEntity.ok("Category Deleted Successfully");
 }

}
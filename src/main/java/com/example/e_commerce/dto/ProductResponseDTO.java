package com.example.e_commerce.dto;

public class ProductResponseDTO {
	
	    private Long productId;
	    private String productName;
	    private String description;
	    private Double price;
	    private Double discount;
	    private Double sellingPrice;
	    private Integer stock;
	    private String brand;
	    
	    private String categoryName;

		public Long getProductId() {
			return productId;
		}

		public void setProductId(Long productId) {
			this.productId = productId;
		}

		public String getProductName() {
			return productName;
		}

		public void setProductName(String productName) {
			this.productName = productName;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public Double getPrice() {
			return price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		public Double getDiscount() {
			return discount;
		}

		public void setDiscount(Double discount) {
			this.discount = discount;
		}

		public Double getSellingPrice() {
			return sellingPrice;
		}

		public void setSellingPrice(Double sellingPrice) {
			this.sellingPrice = sellingPrice;
		}

		public Integer getStock() {
			return stock;
		}

		public void setStock(Integer stock) {
			this.stock = stock;
		}

		public String getBrand() {
			return brand;
		}

		public void setBrand(String brand) {
			this.brand = brand;
		}

		public String getCategoryName() {
			return categoryName;
		}

		public void setCategoryName(String categoryName) {
			this.categoryName = categoryName;
		}
	        

}

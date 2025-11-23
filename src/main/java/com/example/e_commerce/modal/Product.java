package com.example.e_commerce.modal;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

	@Entity
	public class Product {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long productId;
		
		private String productName;
		private String description;
		private Double price;
		private Double discount;
		private Double sellingPrice;
		private Integer stock;
		private String brand;
		
		@ManyToOne
		@JoinColumn(name = "category_id")
		private Category category;
		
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
		public Category getCategory() {
			return category;
		}
		public void setCategory(Category category) {
			this.category = category;
		}
		


	}




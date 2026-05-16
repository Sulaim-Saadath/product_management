package project.product_management.service;


import java.util.List;

import project.product_management.entity.Product;

public interface ProductService {
	String addProduct(Product product);
	String updateProduct(Product prodcut);
	String deleteProduct(Long productId);
	Product viewProduct(Long productId);
	List<Product> viewAllProducts();
}

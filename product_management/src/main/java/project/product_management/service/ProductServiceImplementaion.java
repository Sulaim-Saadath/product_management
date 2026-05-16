package project.product_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.product_management.entity.Product;
import project.product_management.repository.ProductRepository;

@Service
public class ProductServiceImplementaion implements ProductService {

	ProductRepository productRepository;

	@Autowired
	public ProductServiceImplementaion(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}

	public ProductServiceImplementaion() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String addProduct(Product product) {
		productRepository.save(product);
		return "Product Added succesfully";
	}

	@Override
	public String updateProduct(Product product) {
		productRepository.save(product);
		return "Product Updated Succesfully";
	}

	@Override
	public String deleteProduct(Long productId) {
		productRepository.findById(productId);
		return "Product Deleted Successfully";
	}

	@Override
	public Product viewProduct(Long productId) {
		return productRepository.findById(productId).get();
	}

	@Override
	public List<Product> viewAllProducts() {
		return productRepository.findAll();
	}
}

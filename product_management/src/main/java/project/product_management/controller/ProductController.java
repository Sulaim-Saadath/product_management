package project.product_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import project.product_management.entity.Product;
import project.product_management.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

	ProductService productService;

	@Autowired
	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}

	public ProductController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@PostMapping("/addProduct")
	public String addProduct(@RequestBody Product product) {
		return productService.addProduct(product);
	}

	@PatchMapping("/updateProduct")
	public String updateProduct(@RequestBody Product product) {
		return productService.updateProduct(product);
	}

	@DeleteMapping("/deleteProduct/{productId}")
	public String deleteProduct(@PathVariable Long productId) {
		return productService.deleteProduct(productId);
	}
	
	@GetMapping("/viewProduct/{productId}")
	public Product viewProduct(@PathVariable Long productId) {
		return productService.viewProduct(productId);
	}
	
	@GetMapping("/viewAllProducts")
	public List<Product> viewAllProducts() {
		return productService.viewAllProducts();
	}
}

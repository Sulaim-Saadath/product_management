package project.product_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import project.product_management.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
 
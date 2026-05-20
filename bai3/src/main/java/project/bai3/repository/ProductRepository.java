package project.bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai3.enity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>  {
}

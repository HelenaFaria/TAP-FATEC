package fatec.com.products.repositories;

import org.springframework.data.jpa.repository.jpaRepository;

import fatec.com.products.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
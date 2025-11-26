package ma.mundiapolis.thymeleafMohamed.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.mundiapolis.thymeleafMohamed.entities.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {
}

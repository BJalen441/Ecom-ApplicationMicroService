package com.app.ecom.repository;

import com.app.ecom.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActive(boolean active);

    @Query("SELECT p FROM Product p WHERE p.active = true AND p.prodStock > 0 AND LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
//Fist Filtering for products that are only active, podStock is more than 0. etc...
    List<Product> searchProducts(@Param("keyword") String keyword);
}

package com.stackly.inventory.management.repository;

import com.stackly.inventory.management.entity.Product;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Object> findByName(@NotBlank(message = "Product name is required") String name);

    List<Product> findByQuantityLessThan(int i);
}

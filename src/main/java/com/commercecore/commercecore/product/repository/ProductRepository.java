package com.commercecore.commercecore.product.repository;

import com.commercecore.commercecore.customer.entity.Customer;
import com.commercecore.commercecore.product.entity.Product;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
  Optional<Product> findBySku(String sku);

  boolean existsBySku(String sku);

  List<Product> findByNameContainingIgnoreCase(String name);
}

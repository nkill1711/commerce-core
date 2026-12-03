package com.commercecore.commercecore.customer.repository;

import com.commercecore.commercecore.customer.entity.Customer;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

  Optional<Customer> findByEmail(String email);

  boolean existsByEmail(String email);

  List<Customer> findByNameContainingIgnoreCase(String name);
}

package com.commercecore.commercecore.product.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

@Entity
@Table(
    name = "products",
    uniqueConstraints = {@UniqueConstraint(name = "uk_product_sku", columnNames = "sku")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 150)
  private String name;

  @Column(nullable = false, unique = true, length = 50)
  private String sku;

  @Column(length = 500)
  private String description;

  @Column(nullable = false, precision = 19, scale = 4)
  private BigDecimal sellingPrice;

  @Column(nullable = false, precision = 19, scale = 4)
  private BigDecimal costPrice;

  @Column(nullable = false, length = 30)
  private String unit;

  @Column(nullable = false)
  private Boolean active = true;

  @Column(nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();

    if (active == null) {
      active = true;
    }
  }
}

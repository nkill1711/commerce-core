package com.commercecore.commercecore.product.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

  private Long id;

  private String name;

  private String sku;

  private String description;

  private BigDecimal sellingPrice;

  private BigDecimal costPrice;

  private String unit;

  private Boolean active;

  private LocalDateTime createdAt;
}

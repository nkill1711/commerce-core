package com.commercecore.commercecore.product.controller;

import com.commercecore.commercecore.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
  private final CustomerService customerService;
}

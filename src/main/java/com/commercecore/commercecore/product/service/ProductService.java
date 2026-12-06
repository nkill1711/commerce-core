
package com.commercecore.commercecore.product.service;

import com.commercecore.commercecore.common.exception.DuplicateResourceException;
import com.commercecore.commercecore.common.exception.ResourceNotFoundException;
import com.commercecore.commercecore.product.dto.ProductRequest;
import com.commercecore.commercecore.product.dto.ProductResponse;
import com.commercecore.commercecore.product.entity.Product;
import com.commercecore.commercecore.product.repository.ProductRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository productRepository;

  // CREATE PRODUCT
  @Transactional
  public ProductResponse createProduct(ProductRequest request) {

    if (productRepository.existsBySku(request.getSku())) {
      throw new DuplicateResourceException("Product with this SKU already exists");
    }

    Product product = new Product();

    product.setName(request.getName());
    product.setSku(request.getSku());
    product.setDescription(request.getDescription());
    product.setSellingPrice(request.getSellingPrice());
    product.setCostPrice(request.getCostPrice());
    product.setUnit(request.getUnit());

    Product savedProduct = productRepository.save(product);

    return mapToResponse(savedProduct);
  }

  // GET ALL PRODUCTS
  @Transactional(readOnly = true)
  public List<ProductResponse> getAllProducts() {

    return productRepository.findAll().stream().map(this::mapToResponse).toList();
  }

  // GET PRODUCT BY ID
  @Transactional(readOnly = true)
  public ProductResponse getProductById(Long id) {

    Product product =
            productRepository
                    .findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Product not found with ID: " + id));

    return mapToResponse(product);
  }

  // SEARCH PRODUCTS BY NAME
  @Transactional(readOnly = true)
  public List<ProductResponse> searchProducts(String name) {

    return productRepository.findByNameContainingIgnoreCase(name).stream()
            .map(this::mapToResponse)
            .toList();
  }

  // UPDATE PRODUCT
  @Transactional
  public ProductResponse updateProduct(Long id, ProductRequest request) {

    Product product =
            productRepository
                    .findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Product not found with ID: " + id));

    if (!product.getSku().equalsIgnoreCase(request.getSku())
            && productRepository.existsBySku(request.getSku())) {

      throw new DuplicateResourceException("Product with this SKU already exists");
    }

    product.setName(request.getName());
    product.setSku(request.getSku());
    product.setDescription(request.getDescription());
    product.setSellingPrice(request.getSellingPrice());
    product.setCostPrice(request.getCostPrice());
    product.setUnit(request.getUnit());

    Product updatedProduct = productRepository.save(product);

    return mapToResponse(updatedProduct);
  }

  // DELETE PRODUCT
  @Transactional
  public void deleteProduct(Long id) {

    if (!productRepository.existsById(id)) {
      throw new ResourceNotFoundException("Product not found with ID: " + id);
    }

    productRepository.deleteById(id);
  }

  // ENTITY TO DTO MAPPING
  private ProductResponse mapToResponse(Product product) {

    return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getSku(),
            product.getDescription(),
            product.getSellingPrice(),
            product.getCostPrice(),
            product.getUnit(),
            product.getActive(),
            product.getCreatedAt());
  }
}

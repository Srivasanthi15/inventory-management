package com.stackly.inventory.management.service;

import com.stackly.inventory.management.dto.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto addProduct(ProductDto productDto);

    ProductDto getProductById(Long id);

    List<ProductDto> getAllProducts();

    ProductDto updateProduct(Long id, ProductDto productDto);

    ProductDto increaseStock(Long id, int quantity);

    ProductDto decreaseStock(Long id, int quantity);

    List<ProductDto> getLowStockProducts();
}

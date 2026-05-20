package com.stackly.inventory.management.service.impl;

import com.stackly.inventory.management.dto.ProductDto;
import com.stackly.inventory.management.entity.Product;
import com.stackly.inventory.management.exception.ResourceNotFoundException;
import com.stackly.inventory.management.repository.ProductRepository;
import com.stackly.inventory.management.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductDto addProduct(ProductDto productDto) {

        if (productRepository.findByName(productDto.getName()).isPresent()) {
            throw new RuntimeException("Product name already exists");
        }

        Product product = Product.builder()
                .name(productDto.getName())
                .category(productDto.getCategory())
                .price(productDto.getPrice())
                .quantity(productDto.getQuantity())
                .build();

        Product savedProduct = productRepository.save(product);

        return ProductDto.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .category(savedProduct.getCategory())
                .price(savedProduct.getPrice())
                .quantity(savedProduct.getQuantity())
                .build();
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product not found"));

        ProductDto response = new ProductDto();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setCategory(product.getCategory());
        response.setPrice(product.getPrice());
        response.setQuantity(product.getQuantity());

        return response;
    }

    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> products = productRepository.findAll();

        return products.stream().map(product -> {

            ProductDto response = new ProductDto();

            response.setId(product.getId());
            response.setName(product.getName());
            response.setCategory(product.getCategory());
            response.setPrice(product.getPrice());
            response.setQuantity(product.getQuantity());

            return response;

        }).collect(Collectors.toList());
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product not found"));

        product.setName(productDto.getName());
        product.setCategory(productDto.getCategory());
        product.setPrice(productDto.getPrice());
        product.setQuantity(productDto.getQuantity());

        Product updatedProduct = productRepository.save(product);

        ProductDto response = new ProductDto();

        response.setId(updatedProduct.getId());
        response.setName(updatedProduct.getName());
        response.setCategory(updatedProduct.getCategory());
        response.setPrice(updatedProduct.getPrice());
        response.setQuantity(updatedProduct.getQuantity());

        return response;
    }

    @Override
    public ProductDto increaseStock(Long id, int quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product not found"));

        product.setQuantity(product.getQuantity() + quantity);

        Product updatedProduct = productRepository.save(product);

        ProductDto response = new ProductDto();

        response.setId(updatedProduct.getId());
        response.setName(updatedProduct.getName());
        response.setCategory(updatedProduct.getCategory());
        response.setPrice(updatedProduct.getPrice());
        response.setQuantity(updatedProduct.getQuantity());

        return response;
    }

    @Override
    public ProductDto decreaseStock(Long id, int quantity) {

        Product product = productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product not found"));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - quantity);

        Product updatedProduct = productRepository.save(product);

        ProductDto response = new ProductDto();

        response.setId(updatedProduct.getId());
        response.setName(updatedProduct.getName());
        response.setCategory(updatedProduct.getCategory());
        response.setPrice(updatedProduct.getPrice());
        response.setQuantity(updatedProduct.getQuantity());

        return response;
    }

    @Override
    public List<ProductDto> getLowStockProducts() {
        List<Product> products = productRepository.findByQuantityLessThan(200);

        return products.stream().map(product -> {

            ProductDto response = new ProductDto();

            response.setId(product.getId());
            response.setName(product.getName());
            response.setCategory(product.getCategory());
            response.setPrice(product.getPrice());
            response.setQuantity(product.getQuantity());

            return response;

        }).toList();
    }

}

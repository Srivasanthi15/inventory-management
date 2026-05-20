package com.stackly.inventory.management.controller;

import com.stackly.inventory.management.dto.ProductDto;
import com.stackly.inventory.management.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ProductDto addProduct(@Valid @RequestBody ProductDto productDto) {
        return productService.addProduct(productDto);
    }

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @GetMapping
    public List<ProductDto> getAllProducts() {
        return productService.getAllProducts();
    }

    @PutMapping("/{id}")
    public ProductDto updateProduct(@PathVariable Long id,
                                    @RequestBody ProductDto productDto) {

        return productService.updateProduct(id, productDto);
    }
    @PatchMapping("/{id}/increase")
    public ProductDto increaseStock(@PathVariable Long id,
                                    @RequestParam int quantity) {

        return productService.increaseStock(id, quantity);
    }

    @PatchMapping("/{id}/decrease")
    public ProductDto decreaseStock(@PathVariable Long id,
                                    @RequestParam int quantity) {

        return productService.decreaseStock(id, quantity);
    }
    @GetMapping("/low-stock")
    public List<ProductDto> getLowStockProducts() {
        return productService.getLowStockProducts();
    }
}


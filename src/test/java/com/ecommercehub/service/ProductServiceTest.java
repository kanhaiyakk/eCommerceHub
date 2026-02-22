package com.ecommercehub.service;

import com.ecommercehub.dto.ProductDTO;
import com.ecommercehub.entity.Category;
import com.ecommercehub.entity.Product;
import com.ecommercehub.exception.ResourceNotFoundException;
import com.ecommercehub.repository.CategoryRepository;
import com.ecommercehub.repository.ProductRepository;
import com.ecommercehub.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private Category category;
    private ProductDTO productDTO;

    @BeforeEach
    public void setup() {
        category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(1200.0);
        product.setCategory(category);
        product.setStockQuantity(10);
        product.setActive(true);

        productDTO = new ProductDTO();
        productDTO.setName("Laptop");
        productDTO.setPrice(1200.0);
        productDTO.setCategoryId(1L);
        productDTO.setStockQuantity(10);
        productDTO.setActive(true);
    }

    @Test
    public void testCreateProduct() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productRepository.save(any(Product.class))).thenReturn(product);

        ProductDTO savedProduct = productService.createProduct(productDTO);

        assertNotNull(savedProduct);
        assertEquals("Laptop", savedProduct.getName());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    public void testGetProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        ProductDTO foundProduct = productService.getProductById(1L);

        assertNotNull(foundProduct);
        assertEquals("Laptop", foundProduct.getName());
    }

    @Test
    public void testGetProductByIdNotFound() {
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            productService.getProductById(1L);
        });
    }
}

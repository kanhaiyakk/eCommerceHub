package com.ecommercehub.service;

import com.ecommercehub.dto.ProductDTO;
import com.ecommercehub.dto.ProductResponse;

public interface ProductService {
    ProductDTO createProduct(ProductDTO productDTO);
    ProductDTO getProductById(Long id);
    ProductResponse getAllProducts(int pageNo, int pageSize, String sortBy, String sortDir, 
                                   Long categoryId, String keyword, Double minPrice, Double maxPrice);
    ProductDTO updateProduct(Long id, ProductDTO productDTO);
    void deleteProduct(Long id);
}

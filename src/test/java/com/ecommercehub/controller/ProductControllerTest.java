package com.ecommercehub.controller;

import com.ecommercehub.dto.CategoryDTO;
import com.ecommercehub.dto.ProductDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testCreateAndGetProduct() throws Exception {
        // 1. Create a Category
        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setName("Electronics");
        categoryDTO.setDescription("Electronic gadgets");

        MvcResult categoryResult = mockMvc.perform(post("/api/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(categoryDTO)))
                .andExpect(status().isCreated())
                .andReturn();

        CategoryDTO savedCategory = objectMapper.readValue(
                categoryResult.getResponse().getContentAsString(), CategoryDTO.class);

        // 2. Create a Product
        ProductDTO productDTO = new ProductDTO();
        productDTO.setName("Smartphone");
        productDTO.setDescription("Latest flagship smartphone");
        productDTO.setPrice(999.99);
        productDTO.setStockQuantity(50);
        productDTO.setCategoryId(savedCategory.getId());
        productDTO.setActive(true);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Smartphone"))
                .andExpect(jsonPath("$.price").value(999.99));

        // 3. Get all products
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    public void testGetAllProductsUnauthorized() throws Exception {
        // Publicly accessible
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk());
    }

    @Test
    public void testCreateProductUnauthorized() throws Exception {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setName("Smartphone");
        
        // Should be forbidden for non-admin/unauthenticated
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productDTO)))
                .andExpect(status().isUnauthorized());
    }
}

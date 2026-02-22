package com.ecommercehub.config;

import com.ecommercehub.entity.Category;
import com.ecommercehub.entity.Product;
import com.ecommercehub.entity.Role;
import com.ecommercehub.entity.RoleName;
import com.ecommercehub.repository.CategoryRepository;
import com.ecommercehub.repository.ProductRepository;
import com.ecommercehub.repository.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        logger.info("Checking if data initialization is required...");
        // Initialize Roles if they don't exist
        if (roleRepository.findByName(RoleName.ROLE_USER).isEmpty()) {
            logger.info("Initializing roles...");
            roleRepository.save(new Role(null, RoleName.ROLE_USER));
        }
        if (roleRepository.findByName(RoleName.ROLE_ADMIN).isEmpty()) {
            roleRepository.save(new Role(null, RoleName.ROLE_ADMIN));
        }

        if (categoryRepository.count() == 0) {
            logger.info("Seeding database with sample products and categories...");
            Category electronics = new Category();
            electronics.setName("Electronics");
            electronics.setDescription("Gadgets and devices");

            Category books = new Category();
            books.setName("Books");
            books.setDescription("Academic and Fiction books");

            Category clothing = new Category();
            clothing.setName("Clothing");
            clothing.setDescription("Men and Women fashion");

            categoryRepository.saveAll(Arrays.asList(electronics, books, clothing));

            Product laptop = new Product();
            laptop.setName("Gaming Laptop");
            laptop.setDescription("High performance gaming laptop with RTX 4080");
            laptop.setPrice(1999.99);
            laptop.setStockQuantity(10);
            laptop.setActive(true);
            laptop.setCategory(electronics);
            laptop.setImageUrl("https://images.unsplash.com/photo-1603302576837-37561b2e2302");

            Product phone = new Product();
            phone.setName("Smartphone Pro");
            phone.setDescription("Latest smartphone with triple camera setup");
            phone.setPrice(999.00);
            phone.setStockQuantity(25);
            phone.setActive(true);
            phone.setCategory(electronics);
            phone.setImageUrl("https://images.unsplash.com/photo-1511707171634-5f897ff02aa9");

            Product book1 = new Product();
            book1.setName("Clean Code");
            book1.setDescription("A Handbook of Agile Software Craftsmanship");
            book1.setPrice(35.50);
            book1.setStockQuantity(50);
            book1.setActive(true);
            book1.setCategory(books);
            book1.setImageUrl("https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c");

            productRepository.saveAll(Arrays.asList(laptop, phone, book1));
        }
    }
}

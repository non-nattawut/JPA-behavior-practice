package com.udong.databasebehaviorpractice;

import com.udong.databasebehaviorpractice.entities.Category;
import com.udong.databasebehaviorpractice.entities.Product;
import com.udong.databasebehaviorpractice.repositories.CategoryRepository;
import com.udong.databasebehaviorpractice.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class DatabaseBehaviorPracticeApplicationTests {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testDatabaseLoad() {
        List<Category> categories = categoryRepository.findAll();
        assertThat(categories).hasSize(2);

        List<Product> products = productRepository.findAll();
        assertThat(products).hasSize(3);
        assertThat(products.get(0).getCategory()).isNotNull();
    }
}

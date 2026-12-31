package com.commercex.product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("local")
class ProductRepositoryTest {

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    ProductRepository productRepository;

    @Test
    void savesNewProductWithDefaults() {
        Category phones = categoryRepository.save(new Category("Phones", "phones", null, null));

        Product saved = productRepository.saveAndFlush(new Product(
                "iPhone 16", "IPH-16", "Apple", phones, "Latest iPhone", new BigDecimal("79999.00")));

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getStatus()).isEqualTo(ProductStatus.DRAFT);
        assertThat(saved.getCurrency()).isEqualTo("INR");
        assertThat(saved.getVersion()).isEqualTo(0);
        assertThat(saved.getCreatedAt()).isEqualTo(saved.getUpdatedAt());
    }

    @Test
    void rejectsZeroPrice() {
        Category phones = categoryRepository.save(new Category("Phones", "phones", null, null));

        assertThatThrownBy(() -> new Product(
                "Free Phone", "FREE-1", "Acme", phones, "Should fail", BigDecimal.ZERO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("price must be greater than 0");
    }
}
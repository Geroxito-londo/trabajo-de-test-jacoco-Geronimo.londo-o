package com.cesde.testinglab.repository;

import com.cesde.testinglab.entity.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class ProductRepositoryIT {

    @Autowired
    private ProductRepository productRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    @DisplayName("findByActiveTrue returns only active items")
    void findByActiveTrue_isActive_returnsList() {

        // Arrange
        Product active = new Product();
        active.setName("Laptop Lenovo");
        active.setBasePrice(2_500_000.0);
        active.setActive(true);

        entityManager.persist(active);
        entityManager.flush();

        Product inactive = new Product();
        inactive.setName("Mouse");
        inactive.setBasePrice(50_000.0);
        inactive.setActive(false);

        entityManager.persist(inactive);
        entityManager.flush();

        // Act
        List<Product> actives = productRepository.findByActiveTrue();

        // Assert
        assertEquals(1, actives.size());
        assertEquals("Laptop Lenovo", actives.get(0).getName());
    }
}
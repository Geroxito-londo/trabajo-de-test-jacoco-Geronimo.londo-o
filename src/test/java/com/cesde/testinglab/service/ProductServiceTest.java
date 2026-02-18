package com.cesde.testinglab.service;

import com.cesde.testinglab.entity.Product;
import com.cesde.testinglab.repository.ProductRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Laptop Lenovo");
        product.setBasePrice(2_500_000.0);
        product.setActive(true);
    }

    // ============================================
    // TEST 1: create() - CASO FELIZ
    // ============================================
    @Test
    @DisplayName("create() with valid price saves and returns product")
    void create_validPrice_returnsProduct() {
        // Arrange
        when(productRepository.save(any(Product.class))).thenReturn(product);

        // Act
        Product result = productService.create(product);

        // Assert
        assertNotNull(result);
        assertEquals("Laptop Lenovo", result.getName());
        assertEquals(2_500_000.0, result.getBasePrice());
        assertTrue(result.getActive());
        verify(productRepository).save(any(Product.class));
    }

    // ============================================
    // TEST 2: create() - TODOS LOS CASOS INVÁLIDOS (null, cero, negativo)
    // ============================================
    @Test
    @DisplayName("create() with invalid price (null/zero/negative) throws exception")
    void create_invalidPrice_throwsException() {
        // Test con precio null
        product.setBasePrice(null);
        assertThrows(IllegalArgumentException.class, () -> productService.create(product));
        verify(productRepository, never()).save(any());

        // Test con precio cero
        product.setBasePrice(0.0);
        assertThrows(IllegalArgumentException.class, () -> productService.create(product));
        verify(productRepository, never()).save(any());

        // Test con precio negativo
        product.setBasePrice(-100.0);
        assertThrows(IllegalArgumentException.class, () -> productService.create(product));
        verify(productRepository, never()).save(any());
    }


    @Test
    @DisplayName("findById() with existing id returns product")
    void findById_exists_returnsProduct() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        // Act
        Product result = productService.findById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Laptop Lenovo", result.getName());
        verify(productRepository).findById(1L);
    }    // En este caso verifico que si el producto existe,
         // el servicio lo retorne correctamente.
       // Simulo la respuesta del repositorio
        // y compruebo que el método findById se ejecute como debe.


    // ============================================
    // TEST 4: findById() - PRODUCTO NO EXISTE
    // ============================================
    @Test
    @DisplayName("findById() non-existent id throws RuntimeException")
    void findById_doesNotExist_throwsException() {
        // Arrange
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> productService.findById(99L));
        assertTrue(ex.getMessage().contains("not found"));
        verify(productRepository).findById(99L);
    }


    @Test
    @DisplayName("listAssets() returns active products")
    void listAssets_returnsActiveProducts() {
        // Arrange
        when(productRepository.findByActiveTrue()).thenReturn(List.of(product));

        // Act
        List<Product> result = productService.listAssets();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop Lenovo", result.get(0).getName());
        verify(productRepository).findByActiveTrue();
    }    // Este test comprueba que el servicio retorne los productos activos.
        // Simulo que el repositorio devuelve una lista con datos
        // y verific o que la respuesta tenga el tamaño esperado
        // y que el método correcto del repositorio sea llamado.

    @Test
    @DisplayName("listAssets() returns empty list when no active products")
    void listAssets_noActive_returnsEmptyList() {
        // Arrange
        when(productRepository.findByActiveTrue()).thenReturn(List.of());

        // Act
        List<Product> result = productService.listAssets();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(productRepository).findByActiveTrue();
    }  // Aquí pruebo el caso donde no hay productos activos.
       // El servicio debería devolver una lista vacía,
       // pero no nula, para evitar errores en el consumo del método.


    @Test
    @DisplayName("listExpensive() returns products filtered by price")
    void listExpensive_filtersCorrectly() {
        // Arrange
        Double minPrice = 2_000_000.0;
        when(productRepository.findByBasePriceGreaterThan(minPrice)).thenReturn(List.of(product));

        // Act - Caso con resultados
        List<Product> resultWithProducts = productService.listExpensive(minPrice);

        // Assert - Caso con resultados
        assertNotNull(resultWithProducts);
        assertEquals(1, resultWithProducts.size());
        verify(productRepository).findByBasePriceGreaterThan(minPrice);

        // Arrange - Caso sin resultados
        Double higherPrice = 3_000_000.0;
        when(productRepository.findByBasePriceGreaterThan(higherPrice)).thenReturn(List.of());

        // Act - Caso sin resultados
        List<Product> resultEmpty = productService.listExpensive(higherPrice);

        // Assert - Caso sin resultados
        assertNotNull(resultEmpty);
        assertTrue(resultEmpty.isEmpty());
        verify(productRepository).findByBasePriceGreaterThan(higherPrice);
        // En este test verifico que el servicio filtre productos
        // según un precio mínimo. Pruebo tanto el caso donde
       // sí hay resultados como cuando no hay ninguno,
        // asegurando que el filtro funcione correctamente.
    }
}
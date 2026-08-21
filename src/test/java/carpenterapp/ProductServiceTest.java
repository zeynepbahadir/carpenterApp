package carpenterapp;

import carpenterapp.dto.ProductDetailDto;
import carpenterapp.dto.ProductSummaryDto;
import carpenterapp.entity.Product;
import carpenterapp.repository.ProductRepository;
import carpenterapp.service.ProductService;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    private static final Long TEST_ID = 1L;
    private static final String TEST_NAME = "Test Product";
    private static final Double TEST_PRICE = 500.0;

    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productRepository);
    }

    @Test
    void getAllProducts_shouldReturnAllProducts_whenProductExists() {
        // arrange
        final int amount = 5;
        List<Product> products = new ArrayList<>();
        for (int i = 1; i <= amount; i ++) {
            products.add(createTestProduct((long) i, TEST_NAME + i));
        }

        when(productRepository.findAll()).thenReturn(products);

        // act
        List<ProductSummaryDto> result = productService.getAllProducts();

        // assert
        assertEquals(amount, result.size());
    }

    @Test
    void getAllProducts_shouldReturnEmptyList_whenProductExists() {
        // arrange
        when(productRepository.findAll()).thenReturn(List.of());

        // act
        List<ProductSummaryDto> result = productService.getAllProducts();

        // assert
        assertTrue(result.isEmpty());
    }

    @Test
    void getProductById_shouldReturnProduct_whenProductExists() {
        // arrange
        Product product = createTestProduct(TEST_ID, TEST_NAME);

        when(productRepository.findById(TEST_ID)).thenReturn(Optional.of(product));

        // act
        ProductDetailDto result = productService.getProductById(TEST_ID);

        // assert
        assertEquals(TEST_NAME, result.getName());
        assertEquals(TEST_PRICE, result.getPrice());

    }

    @Test
    void getProductById_shouldReturnNull_whenProductDoesNotExist() {
        // arrange
        when(productRepository.findById(TEST_ID)).thenReturn(Optional.empty());

        // assert
        assertThrows(RuntimeException.class, () -> productService.getProductById(TEST_ID));
    }

    @Test
    void createProduct_shouldReturnProductWithDetails() {
        // arrange
        Product productToSave = new Product();
        productToSave.setName(TEST_NAME);
        productToSave.setPrice(TEST_PRICE);

        Product savedProduct = createTestProduct(TEST_ID, TEST_NAME);

        when(productRepository.save(productToSave)).thenReturn(savedProduct);

        // act
        ProductDetailDto result = productService.createProduct(productToSave);

        // assert
        assertEquals(TEST_ID, result.getId());
        assertEquals(TEST_NAME, result.getName());
        assertEquals(TEST_PRICE, result.getPrice());
    }

    @Test
    void deleteProduct_shouldDeleteProduct() {
        productService.deleteProduct(TEST_ID);

        verify(productRepository, times(1)).deleteById(TEST_ID);
    }

    private Product createTestProduct(Long id, String name) {
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setPrice(ProductServiceTest.TEST_PRICE);
        return product;
    }
}

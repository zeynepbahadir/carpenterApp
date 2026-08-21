package carpenterapp.service;

import carpenterapp.dto.ProductDetailDto;
import carpenterapp.dto.ProductSummaryDto;
import carpenterapp.entity.Product;
import carpenterapp.mapper.ProductMapper;
import carpenterapp.repository.ProductRepository;
import java.util.stream.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductSummaryDto> getAllProducts() {
        return productRepository.findAll().stream()
            .map(ProductMapper::toSummaryDto)
            .collect(Collectors.toList());
    }

    // Even though it's a single query, we add @Transactional: Product's reviews field is lazy
    // if reviews is accessed before this method finishes (e.g. when mapping to a DTO) the session must stay open
    @Transactional(readOnly = true)
    public ProductDetailDto getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found: " + id));
        return ProductMapper.toDetailDto(product);
    }
    public ProductDetailDto createProduct(Product product) {
        Product savedProduct = productRepository.save(product);
        return ProductMapper.toDetailDto(savedProduct);
    }
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}

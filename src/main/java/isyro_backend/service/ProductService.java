package isyro_backend.service;

import isyro_backend.dto.product.ProductRequest;
import isyro_backend.dto.product.ProductResponse;
import isyro_backend.entity.Business;
import isyro_backend.entity.Product;
import isyro_backend.exceptions.BusinessNotFoundException;
import isyro_backend.exceptions.ProductNotFoundException;
import isyro_backend.mapper.ProductMapper;
import isyro_backend.repository.BusinessRepository;
import isyro_backend.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final BusinessRepository businessRepository;
    private final ProductMapper productMapper;

    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        Business business = findBusiness(request.getBusinessId());
        Product product = productMapper.toProduct(request);
        product.setBusiness(business);
        Product saved = productRepository.save(product);
        log.info("Created product with id {}", saved.getId());
        return productMapper.toProductResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream().map(productMapper::toProductResponse).toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse getProductById(long id) {
        return productMapper.toProductResponse(findProduct(id));
    }

    @Transactional
    public ProductResponse updateProduct(long id, ProductRequest request) {
        Product existing = findProduct(id);
        Business business = findBusiness(request.getBusinessId());
        productMapper.updateProduct(request, existing);
        existing.setBusiness(business);
        Product saved = productRepository.save(existing);
        log.info("Updated product with id {}", id);
        return productMapper.toProductResponse(saved);
    }

    @Transactional
    public void deleteProduct(long id) {
        Product existing = findProduct(id);
        productRepository.delete(existing);
        log.info("Deleted product with id {}", id);
    }

    private Product findProduct(long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id " + id));
    }

    private Business findBusiness(Long id) {
        return businessRepository.findById(id)
                .orElseThrow(() -> new BusinessNotFoundException("Business not found with id " + id));
    }

    public ProductResponse getProductByName(String name) {
        ProductResponse response = productMapper.toProductResponse(productRepository.findByName(name)
        .orElseThrow(() -> new ProductNotFoundException("Product not found with name " + name)));
        log.info("Returned product with name {}", name);
        return response;
    }
}

package isyro_backend.service;

import isyro_backend.dto.product.ProductRequest;
import isyro_backend.dto.product.ProductResponse;
import isyro_backend.dto.PageResponse;
import isyro_backend.entity.Business;
import isyro_backend.entity.Product;
import isyro_backend.enums.Availability;
import isyro_backend.exceptions.BusinessNotFoundException;
import isyro_backend.exceptions.ProductNotFoundException;
import isyro_backend.exceptions.TooManyImagesException;
import isyro_backend.mapper.ProductMapper;
import isyro_backend.repository.BusinessRepository;
import isyro_backend.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Slf4j
@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final BusinessRepository businessRepository;
    private final ProductMapper productMapper;
    private final CloudinaryService cloudinaryService;
    private final Executor imageUploadExecutor;


    @Transactional
    public ProductResponse createProduct(ProductRequest request, List<MultipartFile> images) {
        Business business = findBusiness(request.getBusinessId());
        Product product = productMapper.toProduct(request);
        product.setBusiness(business);

        if (images != null && images.size() > 10) {
            throw new TooManyImagesException("Too many images");
        }

        CompletableFuture<List<String>> list = uploadProductImages(images);
        List<String> image = list.join();
        product.setImages(image);
        Product saved = productRepository.save(product);
        log.info("Created product with id {}", saved.getId());
        return productMapper.toProductResponse(saved);
    }

    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getAllProducts(int page, int size) {
        if (page < 0 || size < 1 || size > 300) {
            throw new IllegalArgumentException("Page must be non-negative and size must be between 1 and 300");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductResponse> result = productRepository.findAll(pageable)
                .map(productMapper::toProductResponse);
        return new PageResponse<>(result.getContent(), result.getNumber(), result.getSize(),
                result.getTotalElements(), result.getTotalPages(), result.isFirst(), result.isLast());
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


    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByName(String name) {
        List<Product> productList = productRepository.findByNameContainingIgnoreCase(name);
        log.info("Found {} products", productList.size());
        return productList.stream().map(productMapper::toProductResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCategory(String category) {
        List<Product> productList = productRepository.findByCategoriesContaining(category);
        log.info("Found {} products by category", productList.size());
        return productList.stream().map(productMapper::toProductResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getProductByAvailability(Availability availability) {

        List<Product> productList = productRepository.findByAvailability(availability);

        log.info("Found {} products by availability", productList.size());
        return productList.stream().map(productMapper::toProductResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCollection(String collection) {
        return productRepository.findByCollectionContaining(collection).stream()
                .map(productMapper::toProductResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCollectionSortedByPrice(String collection, boolean ascending) {
        Sort sort = Sort.by(ascending ? Sort.Direction.ASC : Sort.Direction.DESC, "price");
        return productRepository.findByCollectionContaining(collection, sort).stream()
                .map(productMapper::toProductResponse).toList();
    }


    private Product findProduct(long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id " + id));
    }

    private Business findBusiness(Long id) {
        return businessRepository.findById(id)
                .orElseThrow(() -> new BusinessNotFoundException("Business not found with id " + id));
    }


    private CompletableFuture<List<String>> uploadProductImages(List<MultipartFile> images) {
        if (images == null || images.isEmpty()) {
            return CompletableFuture.completedFuture(List.of());
        }

        return CompletableFuture.supplyAsync(()->{
            try{
                return cloudinaryService.uploadImages(images);
            } catch (IOException exception) {
                log.error("{} image upload failed", "productImages", exception);
                return null;
            }
        }, imageUploadExecutor);
    }
}

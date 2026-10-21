package isyro_backend.service;

import isyro_backend.dto.product.ProductRequest;
import isyro_backend.dto.product.ProductResponse;
import isyro_backend.entity.Business;
import isyro_backend.entity.Product;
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

        if(images.size()>10){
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


    private CompletableFuture<List<String>> uploadProductImages(List<MultipartFile> images) {

        if(images == null){
            CompletableFuture.completedFuture(null);
        }

        return CompletableFuture.supplyAsync(()->{
            try{
                assert images != null;
                return cloudinaryService.uploadImages(images);
            } catch (IOException exception) {
                log.error("{} image upload failed", "productImages", exception);
                return null;
            }
        }, imageUploadExecutor);
    }
}

package isyro_backend.controller;

import isyro_backend.dto.product.ProductRequest;
import isyro_backend.dto.product.ProductResponse;
import isyro_backend.dto.PageResponse;
import isyro_backend.enums.Availability;
import isyro_backend.service.ProductService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestPart("product") @Valid ProductRequest product,
                                                         @RequestPart("images") List<MultipartFile> images) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(product, images));
    }

    @GetMapping
    public ResponseEntity<PageResponse<ProductResponse>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(productService.getAllProducts(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> getProductsByName(@RequestParam String name) {
        return ResponseEntity.ok(productService.getProductsByName(name));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductResponse>> getProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getProductsByCategory(category));
    }

    @GetMapping("/availability/{availability}")
    public ResponseEntity<List<ProductResponse>> getProductsByAvailability(@PathVariable Availability availability) {
        return ResponseEntity.ok(productService.getProductByAvailability(availability));
    }

    @GetMapping("/collection")
    public ResponseEntity<List<ProductResponse>> getProductsByCollection(
            @RequestParam("collection") String collection,
            @RequestParam(defaultValue = "none") String sort) {
        if ("low-to-high".equalsIgnoreCase(sort) || "asc".equalsIgnoreCase(sort)) {
            return ResponseEntity.ok(productService.getProductsByCollectionSortedByPrice(collection, true));
        }
        if ("high-to-low".equalsIgnoreCase(sort) || "desc".equalsIgnoreCase(sort)) {
            return ResponseEntity.ok(productService.getProductsByCollectionSortedByPrice(collection, false));
        }
        return ResponseEntity.ok(productService.getProductsByCollection(collection));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable long id, @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable long id) {
        productService.deleteProduct(id);
        return ResponseEntity.status(HttpStatus.OK).body("Product with id " + id + " has been deleted");
    }
}

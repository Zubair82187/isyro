package isyro_backend.controller;

import isyro_backend.dto.customer.CustomerQueryRequest;
import isyro_backend.dto.customer.CustomerQueryResponse;
import isyro_backend.dto.PageResponse;
import isyro_backend.service.CustomerQueryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/query")
@AllArgsConstructor
public class CustomerQueryController {
    private final CustomerQueryService customerQueryService;

    @PostMapping
    public ResponseEntity<CustomerQueryResponse> createProductRequest(@RequestBody CustomerQueryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerQueryService.productRequest(request));
    }

    @GetMapping("/business/{businessId}")
    public ResponseEntity<PageResponse<CustomerQueryResponse>> getProductRequests(
            @PathVariable long businessId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(customerQueryService.getProductRequests(businessId, page, size));
    }
}

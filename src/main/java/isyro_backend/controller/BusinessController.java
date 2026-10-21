package isyro_backend.controller;

import isyro_backend.dto.business.BusinessRequest;
import isyro_backend.dto.business.BusinessResponse;
import isyro_backend.service.BusinessService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/business")
@AllArgsConstructor
public class BusinessController {

    private final BusinessService businessService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BusinessResponse> createBusiness(@RequestPart("request") BusinessRequest request,
                                                           @RequestParam(value = "logo", required = false) MultipartFile logo,
                                                           @RequestParam(value = "cover", required = false) MultipartFile cover) {
        return ResponseEntity.status(HttpStatus.CREATED).body(businessService.createBusiness(request, logo, cover));
    }

    @GetMapping
    public ResponseEntity<List<BusinessResponse>> getAllBusinesses() {
        return ResponseEntity.ok(businessService.getAllBusinesses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusinessResponse> getBusinessById(@PathVariable long id) {
        return ResponseEntity.ok(businessService.getBusinessById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusinessResponse> updateBusiness(
            @PathVariable long id, @RequestBody @Valid BusinessRequest request) {
        return ResponseEntity.ok(businessService.updateBusiness(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBusiness(@PathVariable long id) {
        businessService.deleteBusiness(id);
        return ResponseEntity.noContent().build();
    }
}

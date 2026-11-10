package isyro_backend.service;


import isyro_backend.dto.business.BusinessRequest;
import isyro_backend.dto.business.BusinessResponse;
import isyro_backend.entity.Business;
import isyro_backend.exceptions.BusinessNotFoundException;
import isyro_backend.mapper.BusinessMapper;
import isyro_backend.repository.BusinessRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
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
public class BusinessService {

    private final BusinessRepository businessRepository;
    private final BusinessMapper mapper;
    private final CloudinaryService cloudinaryService;
    private final Executor imageUploadExecutor;


    @Transactional
    public BusinessResponse createBusiness(BusinessRequest request,  MultipartFile logo, MultipartFile cover) {
        CompletableFuture<String> logoFuture = uploadImageIfPresent(logo, "Logo");
        CompletableFuture<String> coverFuture = uploadImageIfPresent(cover, "Cover");

        String logoUrl = logoFuture.join();
        String coverUrl = coverFuture.join();

        Business business = mapper.toBusiness(request);
        business.setLogo(logoUrl);
        business.setCover(coverUrl);
        try {
            Business saved = businessRepository.save(business);
            log.info("Created business with id {}", saved.getId());
            return mapper.toBusinessResponse(saved);
        } catch (DataAccessException exception) {
            log.error("Database error while creating business", exception);
            throw exception;
        }
    }

    private CompletableFuture<String> uploadImageIfPresent(MultipartFile file, String imageType) {
        if (file == null || file.isEmpty()) {
            return CompletableFuture.completedFuture(null);
        }

        return CompletableFuture.supplyAsync(() -> {
            try {
                return cloudinaryService.uploadImage(file);
            } catch (IOException exception) {
                log.error("{} image upload failed", imageType, exception);
                return null;
            }
        }, imageUploadExecutor);
    }

    @Transactional(readOnly = true)
    public List<BusinessResponse> getAllBusinesses() {
        try {
            return businessRepository.findAll().stream().map(mapper::toBusinessResponse).toList();
        } catch (DataAccessException exception) {
            log.error("Database error while retrieving businesses", exception);
            throw exception;
        }
    }

    @Transactional(readOnly = true)
    public BusinessResponse getBusinessById(long id) {
        return mapper.toBusinessResponse(findBusiness(id));
    }

    @Transactional
    public BusinessResponse updateBusiness(long id, BusinessRequest request) {
        try {
            Business existing = findBusiness(id);
            mapper.updateBusiness(request, existing);
            Business saved = businessRepository.save(existing);
            log.info("Updated business with id {}", id);
            return mapper.toBusinessResponse(saved);
        } catch (DataAccessException exception) {
            log.error("Database error while updating business with id {}", id, exception);
            throw exception;
        }
    }

    @Transactional
    public void deleteBusiness(long id) {
        try {
            Business existing = findBusiness(id);
            businessRepository.delete(existing);
            log.info("Deleted business with id {}", id);
        } catch (DataAccessException exception) {
            log.error("Database error while deleting business with id {}", id, exception);
            throw exception;
        }
    }

    private Business findBusiness(long id) {
        return businessRepository.findById(id)
                .orElseThrow(() -> new BusinessNotFoundException("Business not found with id " + id));
    }
}

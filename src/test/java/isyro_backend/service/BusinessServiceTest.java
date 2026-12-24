package isyro_backend.service;

import isyro_backend.dto.business.BusinessRequest;
import isyro_backend.dto.business.BusinessResponse;
import isyro_backend.entity.Business;
import isyro_backend.exceptions.BusinessNotFoundException;
import isyro_backend.mapper.BusinessMapper;
import isyro_backend.repository.BusinessRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@ActiveProfiles("test")
class BusinessServiceTest {
    @Mock BusinessRepository repository;
    @Mock BusinessMapper mapper;
    @Mock CloudinaryService cloudinaryService;
    @Mock Executor imageUploadExecutor;
    @InjectMocks BusinessService service;

    private final Executor directExecutor = Runnable::run;

    @Test
    void createBusinessUploadsImagesAndReturnsSavedBusiness() throws Exception {
        BusinessRequest request = new BusinessRequest();
        Business business = new Business();
        BusinessResponse response = new BusinessResponse();
        MockMultipartFile logo = new MockMultipartFile("logo", "logo.png", "image/png", new byte[]{1});
        MockMultipartFile cover = new MockMultipartFile("cover", "cover.png", "image/png", new byte[]{2});
        when(cloudinaryService.uploadImage(logo)).thenReturn("logo-url");
        when(cloudinaryService.uploadImage(cover)).thenReturn("cover-url");
        when(mapper.toBusiness(request)).thenReturn(business);
        when(repository.save(business)).thenReturn(business);
        when(mapper.toBusinessResponse(business)).thenReturn(response);
        BusinessService service = new BusinessService(repository, mapper, cloudinaryService, directExecutor);

        assertSame(response, service.createBusiness(request, logo, cover));
//        assertEquals("logo-url", request.getLogo());
//        assertEquals("cover-url", request.getCover());
        verify(repository).save(business);
    }

    @Test
    void getAllBusinessesMapsEveryEntity() {
        Business first = new Business();
        Business second = new Business();
        BusinessResponse firstResponse = new BusinessResponse();
        BusinessResponse secondResponse = new BusinessResponse();
        when(repository.findAll()).thenReturn(List.of(first, second));
        when(mapper.toBusinessResponse(first)).thenReturn(firstResponse);
        when(mapper.toBusinessResponse(second)).thenReturn(secondResponse);

        assertEquals(List.of(firstResponse, secondResponse), service.getAllBusinesses());
    }

    @Test
    void getBusinessByIdReturnsMappedBusiness() {
        Business business = new Business();
        BusinessResponse response = new BusinessResponse();
        when(repository.findById(7L)).thenReturn(Optional.of(business));
        when(mapper.toBusinessResponse(business)).thenReturn(response);

        assertSame(response, service.getBusinessById(7L));
    }

    @Test
    void getBusinessByIdThrowsWhenMissing() {
        when(repository.findById(7L)).thenReturn(Optional.empty());
        assertThrows(BusinessNotFoundException.class, () -> service.getBusinessById(7L));
    }

    @Test
    void updateBusinessUpdatesAndSavesExistingEntity() {
        BusinessRequest request = new BusinessRequest();
        Business business = new Business();
        BusinessResponse response = new BusinessResponse();
        when(repository.findById(7L)).thenReturn(Optional.of(business));
        when(repository.save(business)).thenReturn(business);
        when(mapper.toBusinessResponse(business)).thenReturn(response);

        assertSame(response, service.updateBusiness(7L, request));
        verify(mapper).updateBusiness(request, business);
        verify(repository).save(business);
    }

    @Test
    void deleteBusinessDeletesFoundEntity() {
        Business business = new Business();
        when(repository.findById(7L)).thenReturn(Optional.of(business));
        service.deleteBusiness(7L);
        verify(repository).delete(business);
    }
}

package isyro_backend.controller;

import isyro_backend.dto.business.BusinessRequest;
import isyro_backend.dto.business.BusinessResponse;
import isyro_backend.enums.BusinessType;
import isyro_backend.service.BusinessService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BusinessController.class)
@ActiveProfiles("test")
class BusinessControllerTest {
    @Autowired MockMvc mockMvc;
    @MockitoBean BusinessService businessService;

    @Test
    void createBusinessReturnsCreatedResponse() throws Exception {
        BusinessResponse response = response(4L, "Cafe");
        when(businessService.createBusiness(any(BusinessRequest.class), any(), any())).thenReturn(response);
        MockMultipartFile request = new MockMultipartFile("request", "", "application/json",
                "{\"name\":\"Cafe\",\"businessType\":\"CLOTHING\"}".getBytes());

        mockMvc.perform(multipart("/api/business")
                        .file(request)
                        .file(new MockMultipartFile("logo", "logo.png", "image/png", new byte[]{1}))
                        .file(new MockMultipartFile("cover", "cover.png", "image/png", new byte[]{2})))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(4))
                .andExpect(jsonPath("$.name").value("Cafe"));
    }

    @Test
    void getAllBusinessesReturnsList() throws Exception {
        when(businessService.getAllBusinesses()).thenReturn(List.of(response(1L, "One"), response(2L, "Two")));
        mockMvc.perform(get("/api/business"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("One"))
                .andExpect(jsonPath("$[1].name").value("Two"));
    }

    @Test
    void getBusinessByIdReturnsResponse() throws Exception {
        when(businessService.getBusinessById(4L)).thenReturn(response(4L, "Cafe"));
        mockMvc.perform(get("/api/business/4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(4))
                .andExpect(jsonPath("$.name").value("Cafe"));
    }

    @Test
    void updateBusinessPassesIdAndBodyToService() throws Exception {
        when(businessService.updateBusiness(eq(4L), any(BusinessRequest.class))).thenReturn(response(4L, "Updated"));
        mockMvc.perform(put("/api/business/4").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Updated\",\"businessType\":\"CLOTHING\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated"));
        verify(businessService).updateBusiness(eq(4L), any(BusinessRequest.class));
    }

    @Test
    void deleteBusinessReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/api/business/4"))
                .andExpect(status().isNoContent());
        verify(businessService).deleteBusiness(4L);
    }

    private static BusinessResponse response(long id, String name) {
        BusinessResponse response = new BusinessResponse();
        response.setId(id);
        response.setName(name);
        response.setBusinessType(BusinessType.CLOTHING);
        return response;
    }
}

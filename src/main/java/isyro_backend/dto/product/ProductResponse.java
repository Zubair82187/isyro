package isyro_backend.dto.product;


import isyro_backend.enums.Availability;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

    private Long id;

    @NonNull
    private String name;

    @NonNull
    private String description;

    @NonNull
    private Long price;

    @NonNull
    private List<String> images;

    @NonNull
    @Enumerated(EnumType.STRING)
    private Availability availability;

    private Long businessId;

    private List<String> categories;

    private List<String> collection;
}

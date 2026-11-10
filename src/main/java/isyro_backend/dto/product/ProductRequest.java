package isyro_backend.dto.product;


import isyro_backend.enums.Availability;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotNull(message = "product name is required")
    private String name;

    @NotNull(message = "description is required")
    private String description;

    @NotNull(message = "price is required")
    private Long price;

    @NotNull(message = "availability is required")
    @Enumerated(EnumType.STRING)
    private Availability availability;


    @NotNull(message = "business id is required")
    private Long businessId;

    private List<String> categories;

    private List<String> collection;
}

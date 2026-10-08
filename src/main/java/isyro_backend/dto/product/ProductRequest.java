package isyro_backend.dto.product;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NonNull
    private String name;

    @NonNull
    private String description;

    @NonNull
    private Long businessId;
}

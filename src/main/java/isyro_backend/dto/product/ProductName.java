package isyro_backend.dto.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
@AllArgsConstructor
public class ProductName {

    @NonNull
    private String name;
}

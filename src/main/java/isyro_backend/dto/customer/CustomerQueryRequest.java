package isyro_backend.dto.customer;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerQueryRequest {

    @NonNull
    private String name;
    @NonNull
    private String phoneNumber;

    private long product;
}
